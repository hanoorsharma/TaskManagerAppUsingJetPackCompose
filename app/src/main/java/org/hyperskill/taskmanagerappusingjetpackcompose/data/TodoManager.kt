package org.hyperskill.taskmanagerappusingjetpackcompose.data

import java.time.Instant
import java.time.InstantSource.system
import java.util.Date

object TodoManager {
    private val todoList = mutableListOf<Todo>()

    fun getAllTodos(): List<Todo> {
        return todoList.toList()
    }
    fun addTodo(title: String){
        todoList.add(Todo(System.currentTimeMillis().toInt(), title, Date.from(Instant.now())))
    }

    fun deleteTodo(id: Int){
        todoList.removeIf {
            it.id == id
        }

    }
}