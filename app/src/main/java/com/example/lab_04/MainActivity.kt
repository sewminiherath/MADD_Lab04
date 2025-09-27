package com.example.todoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.lab_04.R

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var addButton: Button
    private lateinit var viewButton: Button

    companion object {
        val todoList = mutableListOf<String>()  // Shared list
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.editTextTodo)
        addButton = findViewById(R.id.buttonAdd)
        viewButton = findViewById(R.id.buttonView)

        addButton.setOnClickListener {
            val todo = editText.text.toString()
            if (todo.isNotEmpty()) {
                todoList.add(todo)
                editText.text.clear()
            }
        }

        viewButton.setOnClickListener {
            val intent = Intent(this, TodoListActivity::class.java)
            startActivity(intent)
        }
    }
}
