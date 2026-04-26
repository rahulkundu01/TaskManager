package com.taskmanager.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TaskStatus(val displayName: String) {
    TODO("To Do"),
    IN_PROGRESS("In Progress"),
    DONE("Done"),
    BLOCKED("Blocked")
}

enum class TaskPriority(val displayName: String) {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low")
}

enum class TaskTag(val displayName: String) {
    DESIGN("Design"),
    DEV("Dev"),
    QA("QA"),
    RESEARCH("Research"),
    MARKETING("Marketing")
}

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val status: TaskStatus = TaskStatus.TODO,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val tag: TaskTag = TaskTag.DEV,
    val dueDate: String = "",
    val assignee: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
