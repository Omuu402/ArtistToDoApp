package com.example.artisttodo.repository

import androidx.lifecycle.LiveData
import com.example.artisttodo.data.TaskDao
import com.example.artisttodo.data.TaskItem

class TaskRepository(private val taskDao: TaskDao) {
    
    val allTasks: LiveData<List<TaskItem>> = taskDao.getAllTasks()
    
    fun getTasksByStatus(status: String): LiveData<List<TaskItem>> {
        return taskDao.getTasksByStatus(status)
    }

    suspend fun insert(task: TaskItem) {
        taskDao.insert(task)
    }

    suspend fun update(task: TaskItem) {
        taskDao.update(task)
    }

    suspend fun delete(task: TaskItem) {
        taskDao.delete(task)
    }
}
