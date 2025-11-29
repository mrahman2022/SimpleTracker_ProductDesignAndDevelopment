package com.student.simpletracker.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: TaskDao) {
    fun allTasks(): Flow<List<Task>> = dao.getAll()
    suspend fun addTask(task: Task): Long = dao.insert(task)
    suspend fun deleteTask(task: Task) = dao.delete(task)
    suspend fun getTask(id: Long): Task? = dao.getById(id)
}
