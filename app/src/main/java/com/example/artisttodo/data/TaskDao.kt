package com.example.artisttodo.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: TaskItem)

    @Update
    suspend fun update(task: TaskItem)

    @Delete
    suspend fun delete(task: TaskItem)

    @Query("SELECT * FROM task_table WHERE status = :status ORDER BY id DESC")
    fun getTasksByStatus(status: String): LiveData<List<TaskItem>>
    
    @Query("SELECT * FROM task_table ORDER BY id DESC")
    fun getAllTasks(): LiveData<List<TaskItem>>
    
    @Query("SELECT * FROM task_table WHERE id = :taskId")
    fun getTaskById(taskId: Int): LiveData<TaskItem>
}
