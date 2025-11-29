package com.student.simpletracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.student.simpletracker.data.AppDatabase
import com.student.simpletracker.data.Task
import com.student.simpletracker.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = TaskRepository(AppDatabase.getInstance(application).taskDao())

    // StateFlow of current task list
    val tasks: StateFlow<List<Task>> = repo.allTasks()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Add with validation and callback (ok, message)
    fun addTask(title: String, note: String?, onResult: (Boolean, String?) -> Unit) {
        if (title.isBlank()) {
            onResult(false, "Title cannot be empty")
            return
        }
        viewModelScope.launch {
            repo.addTask(Task(title = title.trim(), note = note?.trim()))
            onResult(true, null)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repo.deleteTask(task) }
    }
}
