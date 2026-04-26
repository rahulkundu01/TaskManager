package com.taskmanager.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.taskmanager.app.data.model.*
import com.taskmanager.app.ui.theme.*

// ─── Tag Chip ─────────────────────────────────────────────────────────────────

fun tagColors(tag: TaskTag): Pair<Color, Color> = when (tag) {
    TaskTag.DESIGN    -> TagDesignBg to TagDesignFg
    TaskTag.DEV       -> TagDevBg to TagDevFg
    TaskTag.QA        -> TagQaBg to TagQaFg
    TaskTag.RESEARCH  -> TagResearchBg to TagResearchFg
    TaskTag.MARKETING -> TagMarketingBg to TagMarketingFg
}

fun statusColor(status: TaskStatus): Color = when (status) {
    TaskStatus.TODO        -> StatusTodo
    TaskStatus.IN_PROGRESS -> StatusInProgress
    TaskStatus.DONE        -> StatusDone
    TaskStatus.BLOCKED     -> StatusBlocked
}

fun priorityColor(priority: TaskPriority): Color = when (priority) {
    TaskPriority.HIGH   -> PriorityHigh
    TaskPriority.MEDIUM -> PriorityMed
    TaskPriority.LOW    -> PriorityLow
}

fun assigneeColors(initials: String): Pair<Color, Color> {
    return when (initials.firstOrNull()) {
        'A' -> TagDesignBg to TagDesignFg
        'S' -> TagQaBg to TagQaFg
        'M' -> TagResearchBg to TagResearchFg
        'L' -> TagDevBg to TagDevFg
        else -> TagDevBg to TagDevFg
    }
}

@Composable
fun TagChip(tag: TaskTag, modifier: Modifier = Modifier) {
    val (bg, fg) = tagColors(tag)
    Text(
        text = tag.displayName,
        fontSize = 10.sp,
        fontWeight = FontWeight.Medium,
        color = fg,
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 2.dp)
    )
}

@Composable
fun StatusDot(status: TaskStatus, size: Int = 8) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(statusColor(status))
    )
}

@Composable
fun PriorityBadge(priority: TaskPriority) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(priorityColor(priority))
        )
        Text(priority.displayName, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun AssigneeAvatar(initials: String, size: Int = 24) {
    val (bg, fg) = assigneeColors(initials)
    val displayInit = if (initials.length >= 2) initials.take(2).uppercase() else initials.uppercase()
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(bg),
        contentAlignment = Alignment.Center
    ) {
        Text(displayInit, fontSize = (size * 0.37f).sp, fontWeight = FontWeight.Medium, color = fg)
    }
}

// ─── Task Card (Board View) ────────────────────────────────────────────────────

@Composable
fun TaskCard(task: Task, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = androidx.compose.foundation.BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            TagChip(tag = task.tag)

            Spacer(Modifier.height(6.dp))

            Text(
                text = task.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                PriorityBadge(task.priority)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (task.dueDate.isNotEmpty()) {
                        Text(task.dueDate, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (task.assignee.isNotEmpty()) {
                        AssigneeAvatar(task.assignee, 22)
                    }
                }
            }
        }
    }
}

// ─── Task List Item (List View) ───────────────────────────────────────────────

@Composable
fun TaskListItem(task: Task, onClick: () -> Unit) {
    val isDone = task.status == TaskStatus.DONE
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Check circle
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(if (isDone) StatusDone else Color.Transparent)
                .border(1.5.dp, if (isDone) StatusDone else MaterialTheme.colorScheme.outline, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (isDone) {
                Text("✓", fontSize = 9.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = task.title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "${task.tag.displayName} · ${task.dueDate.ifEmpty { "No date" }}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        TagChip(tag = task.tag)
    }
    HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
}
