package com.taskmanager.app.data.repository

import androidx.room.*
import com.taskmanager.app.data.model.Task
import com.taskmanager.app.data.model.TaskStatus
import kotlinx.coroutines.flow.Flow

// ─── Type Converters ───────────────────────────────────────────────────────────

class Converters {
    @TypeConverter
    fun fromStatus(value: String): com.taskmanager.app.data.model.TaskStatus =
        com.taskmanager.app.data.model.TaskStatus.valueOf(value)

    @TypeConverter
    fun toStatus(status: com.taskmanager.app.data.model.TaskStatus): String = status.name

    @TypeConverter
    fun fromPriority(value: String): com.taskmanager.app.data.model.TaskPriority =
        com.taskmanager.app.data.model.TaskPriority.valueOf(value)

    @TypeConverter
    fun toPriority(priority: com.taskmanager.app.data.model.TaskPriority): String = priority.name

    @TypeConverter
    fun fromTag(value: String): com.taskmanager.app.data.model.TaskTag =
        com.taskmanager.app.data.model.TaskTag.valueOf(value)

    @TypeConverter
    fun toTag(tag: com.taskmanager.app.data.model.TaskTag): String = tag.name
}

// ─── DAO ──────────────────────────────────────────────────────────────────────

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE status = :status ORDER BY createdAt DESC")
    fun getTasksByStatus(status: TaskStatus): Flow<List<Task>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: Long)
}

// ─── Database ─────────────────────────────────────────────────────────────────

@Database(entities = [Task::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile private var INSTANCE: TaskDatabase? = null

        fun getDatabase(context: android.content.Context): TaskDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TaskDatabase::class.java,
                    "task_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
