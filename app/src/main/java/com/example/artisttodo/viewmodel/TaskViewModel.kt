package com.example.artisttodo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.artisttodo.data.AppDatabase
import com.example.artisttodo.data.TaskItem
import com.example.artisttodo.repository.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository
    
    val allTasks: LiveData<List<TaskItem>>
    val todoTasks: LiveData<List<TaskItem>>
    val inProgressTasks: LiveData<List<TaskItem>>
    val doneTasks: LiveData<List<TaskItem>>

    init {
        val taskDao = AppDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(taskDao)
        
        allTasks = repository.allTasks
        todoTasks = repository.getTasksByStatus("To Do")
        inProgressTasks = repository.getTasksByStatus("Working On It")
        doneTasks = repository.getTasksByStatus("Masterpiece")
    }

    fun insert(task: TaskItem) = viewModelScope.launch {
        repository.insert(task)
    }

    fun update(task: TaskItem) = viewModelScope.launch {
        repository.update(task)
    }

    fun delete(task: TaskItem) = viewModelScope.launch {
        repository.delete(task)
    }
}
