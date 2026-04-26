package com.taskmanager.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.taskmanager.app.data.model.Task
import com.taskmanager.app.data.model.TaskStatus
import com.taskmanager.app.ui.components.StatusDot
import com.taskmanager.app.ui.components.TaskCard
import com.taskmanager.app.ui.components.statusColor

data class KanbanColumn(
    val status: TaskStatus,
    val label: String
)

val KANBAN_COLUMNS = listOf(
    KanbanColumn(TaskStatus.TODO, "To Do"),
    KanbanColumn(TaskStatus.IN_PROGRESS, "In Progress"),
    KanbanColumn(TaskStatus.DONE, "Done"),
    KanbanColumn(TaskStatus.BLOCKED, "Blocked"),
)

@Composable
fun BoardScreen(
    tasks: List<Task>,
    onTaskClick: (Task) -> Unit,
    onAddToColumn: (TaskStatus) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KANBAN_COLUMNS.forEach { col ->
            val colTasks = tasks.filter { it.status == col.status }
            KanbanColumnView(
                column = col,
                tasks = colTasks,
                onTaskClick = onTaskClick,
                onAddClick = { onAddToColumn(col.status) }
            )
        }
    }
}

@Composable
fun KanbanColumnView(
    column: KanbanColumn,
    tasks: List<Task>,
    onTaskClick: (Task) -> Unit,
    onAddClick: () -> Unit
) {
    val colColor = statusColor(column.status)

    Column(
        modifier = Modifier
            .width(240.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        // Column Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusDot(column.status)
                Text(column.label, fontSize = 13.sp, fontWeight = FontWeight.Medium)

                // Count badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(horizontal = 7.dp, vertical = 1.dp)
                ) {
                    Text(
                        tasks.size.toString(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            TextButton(
                onClick = onAddClick,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.size(28.dp)
            ) {
                Text("+", fontSize = 20.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)

        // Cards
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tasks.forEach { task ->
                TaskCard(task = task, onClick = { onTaskClick(task) })
            }

            if (tasks.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No tasks",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
