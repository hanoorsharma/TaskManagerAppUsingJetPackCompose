package org.hyperskill.taskmanagerappusingjetpackcompose.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TodoViewModel: ViewModel() {
    private val _todoList = MutableLiveData<List<Todo>>()
    val todoList: LiveData<List<Todo>> = _todoList

    fun getAllTodos() {
        _todoList.value = TodoManager.getAllTodos()
    }

    fun addTodo(title: String) {
        TodoManager.addTodo(title)
        getAllTodos()

    }
    fun deleteTodo(id: Int) {
        TodoManager.deleteTodo(id)
        getAllTodos()

    }
}