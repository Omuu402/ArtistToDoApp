package com.example.artisttodo

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.artisttodo.data.TaskItem
import com.example.artisttodo.databinding.ItemTaskBinding

class TaskAdapter(private val onItemClicked: (TaskItem) -> Unit) :
    ListAdapter<TaskItem, TaskAdapter.TaskViewHolder>(DiffCallback) {

    class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: TaskItem, onItemClicked: (TaskItem) -> Unit) {
            binding.textTitle.text = item.title
            binding.textDesc.text = item.description
            binding.textPriority.text = item.priority

            // Simple coloring logic for priority
            when (item.priority) {
                "High" -> binding.textPriority.setBackgroundColor(Color.parseColor("#D32F2F")) // Red
                "Medium" -> binding.textPriority.setBackgroundColor(Color.parseColor("#FFB300")) // Amber
                "Low" -> binding.textPriority.setBackgroundColor(Color.parseColor("#4CAF50")) // Green
            }

            binding.root.setOnClickListener {
                onItemClicked(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current, onItemClicked)
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<TaskItem>() {
            override fun areItemsTheSame(oldItem: TaskItem, newItem: TaskItem): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: TaskItem, newItem: TaskItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}
