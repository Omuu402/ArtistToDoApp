package com.example.artisttodo

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.artisttodo.data.AppDatabase
import com.example.artisttodo.data.TaskItem
import com.example.artisttodo.databinding.ActivityAddEditTaskBinding
import com.example.artisttodo.viewmodel.TaskViewModel

class AddEditTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditTaskBinding
    private val taskViewModel: TaskViewModel by viewModels()
    private var currentTaskId: Int = -1
    private var currentTask: TaskItem? = null

    private val priorities = arrayOf("High", "Medium", "Low")
    private val statuses = arrayOf("To Do", "Working On It", "Masterpiece")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        setupSpinners()

        currentTaskId = intent.getIntExtra("TASK_ID", -1)
        if (currentTaskId != -1) {
            supportActionBar?.title = "Edit Sketch"
            binding.buttonDelete.visibility = View.VISIBLE
            loadTaskData()
        } else {
            supportActionBar?.title = "New Sketch"
            binding.buttonDelete.visibility = View.GONE
        }

        binding.buttonSave.setOnClickListener { saveTask() }
        binding.buttonDelete.setOnClickListener { confirmDelete() }
    }

    private fun setupSpinners() {
        binding.spinnerPriority.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, priorities)
        binding.spinnerStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statuses)
    }

    private fun loadTaskData() {
        AppDatabase.getDatabase(this).taskDao().getTaskById(currentTaskId).observe(this) { task ->
            if (task != null) {
                currentTask = task
                binding.editTitle.setText(task.title)
                binding.editDescription.setText(task.description)
                binding.spinnerPriority.setSelection(priorities.indexOf(task.priority).takeIf { it >= 0 } ?: 1)
                binding.spinnerStatus.setSelection(statuses.indexOf(task.status).takeIf { it >= 0 } ?: 0)
            }
        }
    }

    private fun saveTask() {
        val title = binding.editTitle.text.toString().trim()
        val desc = binding.editDescription.text.toString().trim()
        val priority = binding.spinnerPriority.selectedItem.toString()
        val status = binding.spinnerStatus.selectedItem.toString()

        if (title.isEmpty()) {
            Toast.makeText(this, "Title cannot be empty.", Toast.LENGTH_SHORT).show()
            return
        }

        val task = TaskItem(
            id = if (currentTaskId == -1) 0 else currentTaskId,
            title = title,
            description = desc,
            priority = priority,
            status = status
        )

        if (currentTaskId == -1) {
            taskViewModel.insert(task)
            Toast.makeText(this, "Idea saved to sketchbook!", Toast.LENGTH_SHORT).show()
        } else {
            taskViewModel.update(task)
            Toast.makeText(this, "Sketchbook updated!", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    private fun confirmDelete() {
        AlertDialog.Builder(this)
            .setTitle("Erase Project?")
            .setMessage("Are you sure you want to permanently erase this sketch?")
            .setPositiveButton("Erase") { _, _ ->
                currentTask?.let { taskViewModel.delete(it) }
                Toast.makeText(this, "Erased.", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Keep", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
