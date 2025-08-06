package org.hyperskill.taskmanagerappusingjetpackcompose.data

import java.time.Instant
import java.util.Date

data class Todo(
    val id: Int,
    val title: String,
    val createdAt: Date
)


fun getFakeTodo(): List<Todo> {
    return listOf<Todo>(
        Todo(1, "Task 1", Date.from(Instant.now())),
        Todo(2, "Task 2", Date.from(Instant.now())),
        Todo(3, "Task 3", Date.from(Instant.now())),
        Todo(4, "Task 4", Date.from(Instant.now())),

    )
}
