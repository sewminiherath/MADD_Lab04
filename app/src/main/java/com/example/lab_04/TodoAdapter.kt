package com.example.todoapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lab_04.R

class TodoAdapter(private val todos: MutableList<String>) :
    RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textView: TextView = itemView.findViewById(R.id.textViewTodo)
        val buttonDelete: Button = itemView.findViewById(R.id.buttonDelete)
        val buttonUpdate: Button = itemView.findViewById(R.id.buttonUpdate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.textView.text = todos[position]

        // Delete
        holder.buttonDelete.setOnClickListener {
            todos.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, todos.size)
        }

        // Update
        holder.buttonUpdate.setOnClickListener {
            todos[position] = todos[position] + " (Updated)"
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = todos.size
}
