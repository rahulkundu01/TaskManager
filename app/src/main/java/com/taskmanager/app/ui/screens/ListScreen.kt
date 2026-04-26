package com.taskmanager.app.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.taskmanager.app.data.model.Task
import com.taskmanager.app.ui.components.TaskListItem

@Composable
fun ListScreen(
    tasks: List<Task>,
    onTaskClick: (Task) -> Unit
) {
    LazyColumn {
        items(tasks, key = { it.id }) { task ->
            TaskListItem(task = task, onClick = { onTaskClick(task) })
        }
    }
}
