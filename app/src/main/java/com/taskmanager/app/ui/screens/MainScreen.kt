package com.taskmanager.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.taskmanager.app.data.model.Task
import com.taskmanager.app.data.model.TaskStatus
import com.taskmanager.app.viewmodel.FilterTab
import com.taskmanager.app.viewmodel.TaskViewModel
import com.taskmanager.app.viewmodel.ViewMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: TaskViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTask by remember { mutableStateOf<Task?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var addToStatus by remember { mutableStateOf(TaskStatus.TODO) }

    val filteredTasks = viewModel.getFilteredTasks()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("My Workspace", fontSize = 18.sp, fontWeight = FontWeight.Medium)
                        Text(
                            "${uiState.tasks.size} task${if (uiState.tasks.size != 1) "s" else ""}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.setViewMode(
                                if (uiState.viewMode == ViewMode.BOARD) ViewMode.LIST else ViewMode.BOARD
                            )
                        }
                    ) {
                        Icon(
                            if (uiState.viewMode == ViewMode.BOARD) Icons.Default.List else Icons.Default.ViewColumn,
                            contentDescription = "Toggle view"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    addToStatus = TaskStatus.TODO
                    showAddDialog = true
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add task")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Filter tabs
            FilterTabs(
                selected = uiState.filterTab,
                onSelect = { viewModel.setFilterTab(it) }
            )

            HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)

            if (uiState.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                when (uiState.viewMode) {
                    ViewMode.BOARD -> BoardScreen(
                        tasks = filteredTasks,
                        onTaskClick = { selectedTask = it },
                        onAddToColumn = { status ->
                            addToStatus = status
                            showAddDialog = true
                        }
                    )
                    ViewMode.LIST -> ListScreen(
                        tasks = filteredTasks,
                        onTaskClick = { selectedTask = it }
                    )
                }
            }
        }
    }

    // Task detail bottom sheet
    selectedTask?.let { task ->
        TaskDetailSheet(
            task = task,
            onDismiss = { selectedTask = null },
            onStatusChange = { status ->
                viewModel.updateTaskStatus(task, status)
                selectedTask = task.copy(status = status)
            },
            onPriorityChange = { priority ->
                viewModel.updateTaskPriority(task, priority)
                selectedTask = task.copy(priority = priority)
            },
            onMarkDone = {
                viewModel.updateTaskStatus(task, TaskStatus.DONE)
                selectedTask = null
            },
            onDelete = {
                viewModel.deleteTask(task)
                selectedTask = null
            }
        )
    }

    // Add task dialog
    if (showAddDialog) {
        AddTaskDialog(
            initialStatus = addToStatus,
            onDismiss = { showAddDialog = false },
            onAdd = { title, description, status, priority, tag, dueDate ->
                viewModel.addTask(title, description, status, priority, tag, dueDate)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun FilterTabs(selected: FilterTab, onSelect: (FilterTab) -> Unit) {
    val tabs = listOf(
        FilterTab.ALL to "All",
        FilterTab.MINE to "Mine",
        FilterTab.OVERDUE to "Overdue"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 0.dp)
    ) {
        tabs.forEach { (tab, label) ->
            val isSelected = selected == tab
            Box(
                modifier = Modifier
                    .height(44.dp)
                    .padding(end = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                TextButton(
                    onClick = { onSelect(tab) },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Text(label, fontSize = 14.sp, fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal)
                }
                if (isSelected) {
                    HorizontalDivider(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .width(40.dp),
                        thickness = 2.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
