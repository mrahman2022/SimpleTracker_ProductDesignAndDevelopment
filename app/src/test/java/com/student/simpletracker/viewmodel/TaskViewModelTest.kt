package com.student.simpletracker.viewmodel

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.student.simpletracker.getOrAwaitValue
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TaskViewModelTest {

    private lateinit var viewModel: TaskViewModel

    @get:Rule
    var instantTaskExecutorRule = InstantTaskExecutorRule()

    @Before
    fun setup() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        viewModel = TaskViewModel(app)
    }

    @Test
    fun addTask_withEmptyTitle_reportsError() {
        viewModel.addTask("", null)

        val error = viewModel.error.getOrAwaitValue()
        assertNotNull(error)
    }

    @Test
    fun addTask_withTitle_addsTask() {
        val taskTitle = "New Task"
        viewModel.addTask(taskTitle, null)

        val tasks = viewModel.tasks.getOrAwaitValue()
        assertEquals(1, tasks.size)
        assertEquals(taskTitle, tasks[0].title)
    }
}
