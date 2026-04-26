package com.taskmanager.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.taskmanager.app.ui.screens.MainScreen
import com.taskmanager.app.ui.theme.TaskManagerTheme
import com.taskmanager.app.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                val taskViewModel: TaskViewModel = viewModel()
                MainScreen(viewModel = taskViewModel)
            }
        }
    }
}
