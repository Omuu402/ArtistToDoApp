package com.example.artisttodo

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.artisttodo.databinding.ActivityMainBinding
import com.example.artisttodo.viewmodel.TaskViewModel
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val taskViewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter
    
    private var currentTab = 0 // 0=ToDo, 1=InProgress, 2=Done

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = TaskAdapter { item ->
            val intent = Intent(this, AddEditTaskActivity::class.java)
            intent.putExtra("TASK_ID", item.id)
            startActivity(intent)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeData() {
        taskViewModel.todoTasks.removeObservers(this)
        taskViewModel.inProgressTasks.removeObservers(this)
        taskViewModel.doneTasks.removeObservers(this)

        when (currentTab) {
            0 -> taskViewModel.todoTasks.observe(this) { updateList(it) }
            1 -> taskViewModel.inProgressTasks.observe(this) { updateList(it) }
            2 -> taskViewModel.doneTasks.observe(this) { updateList(it) }
        }
    }

    private fun updateList(items: List<com.example.artisttodo.data.TaskItem>) {
        if (items.isEmpty()) {
            binding.emptyView.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.emptyView.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
            adapter.submitList(items)
        }
    }

    private fun setupListeners() {
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditTaskActivity::class.java))
        }

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                currentTab = tab?.position ?: 0
                observeData()
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }
}
