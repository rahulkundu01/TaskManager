package com.taskmanager.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.taskmanager.app.data.model.*
import com.taskmanager.app.ui.components.statusColor
import com.taskmanager.app.ui.components.priorityColor

@Composable
fun AddTaskDialog(
    initialStatus: TaskStatus = TaskStatus.TODO,
    onDismiss: () -> Unit,
    onAdd: (title: String, description: String, status: TaskStatus, priority: TaskPriority, tag: TaskTag, dueDate: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(initialStatus) }
    var priority by remember { mutableStateOf(TaskPriority.MEDIUM) }
    var tag by remember { mutableStateOf(TaskTag.DEV) }
    var dueDate by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Text("New Task", fontSize = 18.sp, fontWeight = FontWeight.Medium)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp)
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                    shape = RoundedCornerShape(10.dp)
                )

                OutlinedTextField(
                    value = dueDate,
                    onValueChange = { dueDate = it },
                    label = { Text("Due date (e.g. May 10)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp)
                )

                // Status picker
                Text("Status", fontSize = 11.sp, fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                    TaskStatus.entries.forEach { s ->
                        val selected = status == s
                        val col = statusColor(s)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (selected) col else Color.Transparent)
                                .border(0.5.dp, if (selected) col else MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                                .clickable { status = s }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(s.displayName, fontSize = 10.sp, fontWeight = FontWeight.Medium,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                // Priority picker
                Text("Priority", fontSize = 11.sp, fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TaskPriority.entries.forEach { p ->
                        val selected = priority == p
                        val col = priorityColor(p)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (selected) col else Color.Transparent)
                                .border(0.5.dp, if (selected) col else MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                                .clickable { priority = p }
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(p.displayName, fontSize = 10.sp, fontWeight = FontWeight.Medium,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                // Tag picker
                Text("Tag", fontSize = 11.sp, fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                    TaskTag.entries.forEach { t ->
                        val selected = tag == t
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (selected) MaterialTheme.colorScheme.primary else Color.Transparent)
                                .border(0.5.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                                .clickable { tag = t }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(t.displayName, fontSize = 10.sp, fontWeight = FontWeight.Medium,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onAdd(title.trim(), description.trim(), status, priority, tag, dueDate.trim())
                    }
                },
                enabled = title.isNotBlank()
            ) {
                Text("Add Task")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
