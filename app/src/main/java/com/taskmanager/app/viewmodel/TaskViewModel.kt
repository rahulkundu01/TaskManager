package com.taskmanager.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.taskmanager.app.data.model.*
import com.taskmanager.app.data.repository.TaskDatabase
import com.taskmanager.app.data.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class ViewMode { BOARD, LIST }
enum class FilterTab { ALL, MINE, OVERDUE }

data class UiState(
    val tasks: List<Task> = emptyList(),
    val viewMode: ViewMode = ViewMode.BOARD,
    val filterTab: FilterTab = FilterTab.ALL,
    val isLoading: Boolean = true
)

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        val dao = TaskDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(dao)

        viewModelScope.launch {
            // Seed sample data if empty
            repository.allTasks.firstOrNull()?.let { list ->
                if (list.isEmpty()) seedSampleData()
            }
        }

        viewModelScope.launch {
            repository.allTasks.collect { tasks ->
                _uiState.update { it.copy(tasks = tasks, isLoading = false) }
            }
        }
    }

    fun setViewMode(mode: ViewMode) = _uiState.update { it.copy(viewMode = mode) }

    fun setFilterTab(tab: FilterTab) = _uiState.update { it.copy(filterTab = tab) }

    fun addTask(
        title: String,
        description: String = "",
        status: TaskStatus = TaskStatus.TODO,
        priority: TaskPriority = TaskPriority.MEDIUM,
        tag: TaskTag = TaskTag.DEV,
        dueDate: String = "",
        assignee: String = ""
    ) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.insertTask(
                Task(
                    title = title.trim(),
                    description = description,
                    status = status,
                    priority = priority,
                    tag = tag,
                    dueDate = dueDate,
                    assignee = assignee
                )
            )
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repository.updateTask(task) }
    }

    fun updateTaskStatus(task: Task, status: TaskStatus) {
        viewModelScope.launch { repository.updateTask(task.copy(status = status)) }
    }

    fun updateTaskPriority(task: Task, priority: TaskPriority) {
        viewModelScope.launch { repository.updateTask(task.copy(priority = priority)) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.deleteTask(task) }
    }

    fun getFilteredTasks(): List<Task> {
        val all = _uiState.value.tasks
        return when (_uiState.value.filterTab) {
            FilterTab.ALL -> all
            FilterTab.MINE -> all.filter { it.assignee == "Me" || it.assignee.isEmpty() }
            FilterTab.OVERDUE -> all.filter { it.dueDate.isNotEmpty() && it.status != TaskStatus.DONE }
        }
    }

    private suspend fun seedSampleData() {
        val samples = listOf(
            Task(title = "Design new onboarding flow", status = TaskStatus.TODO, priority = TaskPriority.HIGH, tag = TaskTag.DESIGN, dueDate = "Apr 28", assignee = "AK"),
            Task(title = "Fix authentication bug on iOS", status = TaskStatus.IN_PROGRESS, priority = TaskPriority.HIGH, tag = TaskTag.DEV, dueDate = "Apr 27", assignee = "SJ"),
            Task(title = "Write unit tests for API", status = TaskStatus.IN_PROGRESS, priority = TaskPriority.MEDIUM, tag = TaskTag.QA, dueDate = "Apr 30", assignee = "MR"),
            Task(title = "Update landing page copy", status = TaskStatus.TODO, priority = TaskPriority.LOW, tag = TaskTag.MARKETING, dueDate = "May 2", assignee = "LP"),
            Task(title = "User interview synthesis", status = TaskStatus.DONE, priority = TaskPriority.MEDIUM, tag = TaskTag.RESEARCH, dueDate = "Apr 25", assignee = "AK"),
            Task(title = "Setup CI/CD pipeline", status = TaskStatus.BLOCKED, priority = TaskPriority.HIGH, tag = TaskTag.DEV, dueDate = "Apr 26", assignee = "SJ"),
            Task(title = "Mobile push notifications", status = TaskStatus.TODO, priority = TaskPriority.MEDIUM, tag = TaskTag.DEV, dueDate = "May 5", assignee = "MR"),
            Task(title = "Accessibility audit", status = TaskStatus.DONE, priority = TaskPriority.LOW, tag = TaskTag.QA, dueDate = "Apr 24", assignee = "LP"),
        )
        samples.forEach { repository.insertTask(it) }
    }
}
