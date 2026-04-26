# TaskManager — Mobile Trello App (Android)

A Jetpack Compose Android app that mirrors the Trello experience on mobile.

---

## Features

- **Kanban Board** — Horizontally scrollable columns: To Do, In Progress, Done, Blocked
- **List View** — Toggle between board and list layout
- **Task Cards** — Tag, title, priority badge, due date, assignee avatar
- **Task Detail Sheet** — Tap any card to change status, priority, or delete
- **Add Task Dialog** — Set title, description, status, priority, tag, and due date
- **Filter Tabs** — All / Mine / Overdue
- **Room Database** — Tasks persist locally across app restarts
- **Dark Mode** — Full Material3 dark/light theming

---

## Tech Stack

| Layer | Library |
|-------|---------|
| UI | Jetpack Compose + Material3 |
| State | ViewModel + StateFlow |
| Database | Room (SQLite) |
| Architecture | MVVM |
| Language | Kotlin |

---

## Project Structure

```
app/src/main/java/com/taskmanager/app/
├── MainActivity.kt
├── data/
│   ├── model/
│   │   └── Task.kt              # Task entity + enums
│   └── repository/
│       ├── TaskDatabase.kt      # Room DB, DAO, TypeConverters
│       └── TaskRepository.kt    # Data access layer
├── viewmodel/
│   └── TaskViewModel.kt         # Business logic + UI state
└── ui/
    ├── theme/
    │   └── Theme.kt             # Color palette + MaterialTheme
    ├── components/
    │   └── TaskComponents.kt    # TaskCard, TagChip, PriorityBadge, etc.
    └── screens/
        ├── MainScreen.kt        # Top-level scaffold + tabs
        ├── BoardScreen.kt       # Kanban board with columns
        ├── ListScreen.kt        # Flat list of tasks
        ├── TaskDetailSheet.kt   # Bottom sheet for task editing
        └── AddTaskDialog.kt     # New task creation dialog
```

---

## Getting Started

### Requirements
- Android Studio Ladybug (2024.2.1) or newer
- JDK 17
- Android SDK 35
- Minimum device: Android 8.0 (API 26)

### Steps

1. **Open the project** in Android Studio:
   - File → Open → select the `TaskManager/` folder

2. **Sync Gradle**:
   - Android Studio will prompt to sync — click **Sync Now**

3. **Run the app**:
   - Select a device or emulator (API 26+)
   - Click ▶ Run

> The app seeds 8 sample tasks on first launch automatically.

---

## Adding Features (Ideas)

- **Drag & drop** cards between columns (use `ReorderableColumn` from `sh.calvin.reorderable`)
- **Due date picker** using `DatePickerDialog`
- **Search bar** to filter tasks by title
- **Labels/colors** per task
- **Notifications** for overdue tasks using `WorkManager`
- **Cloud sync** with Firebase Firestore
