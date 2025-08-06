package org.hyperskill.taskmanagerappusingjetpackcompose

import android.R.attr.top
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.hyperskill.taskmanagerappusingjetpackcompose.data.Task
import org.hyperskill.taskmanagerappusingjetpackcompose.ui.theme.TaskManagerAppUsingJetPackComposeTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import org.hyperskill.taskmanagerappusingjetpackcompose.data.TodoListPage
import org.hyperskill.taskmanagerappusingjetpackcompose.data.TodoViewModel
import java.text.SimpleDateFormat
import java.util.Date


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val todoViewModel = ViewModelProvider(this).get(TodoViewModel::class.java)
        setContent {
//            val sampleTasks = listOf(
//                Task(1, "Buy groceries", "Milk, Bread, Eggs", System.currentTimeMillis(), false),
//                Task(2, "Workout", "Gym session", System.currentTimeMillis(), true),
//                Task(3, "Read a book", "Finish Kotlin in Action", System.currentTimeMillis(), false)
//            )
//            TaskListScreen(tasks = sampleTasks, onTaskCheckedChange = { _, _ -> })
            TodoListPage(todoViewModel)

        }
    }

//    @Composable
//    fun TaskItem(task: Task, onCheckedChange: (Boolean) -> Unit) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(12.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            //Title
//            Text(
//                text = task.title,
//                style = MaterialTheme.typography.titleMedium,
//                modifier = Modifier.weight(1f)
//            )
//            //Due Date
////
//            Text(
//                text = SimpleDateFormat("dd/MM/yyyy").format(Date(task.dueDate)),
//                style = MaterialTheme.typography.bodyMedium,
//                modifier = Modifier.padding(end = 12.dp)
//            )
//
//            Checkbox(
//                checked = task.isDone,
//                onCheckedChange = onCheckedChange
//            )
//
//        }
//    }
//
//    @Composable
//    fun TaskListScreen(
//        tasks: List<Task>,
//        onTaskCheckedChange: (Task, Boolean) -> Unit
//    ) {
//        LazyColumn(modifier = Modifier.fillMaxSize()) {
//            itemsIndexed(tasks) { index, task ->
//                TaskItem(
//                    task = task,
//                    onCheckedChange = { isChecked ->
//                        onTaskCheckedChange(task, isChecked)
//                    }
//                )
//            }
//        }
//    }
//
//
//
//    @Preview(showBackground = true)
//    @Composable
//    fun TaskListPreview() {
//        val sampleTasks = listOf(
//            Task(1, "Buy groceries", "Milk, Bread, Eggs", System.currentTimeMillis(), false),
//            Task(2, "Workout", "Gym session", System.currentTimeMillis(), true),
//            Task(3, "Read a book", "Finish Kotlin in Action", System.currentTimeMillis(), false)
//        )
//
//        TaskManagerAppUsingJetPackComposeTheme {
//            TaskListScreen(
//                tasks = sampleTasks,
//                onTaskCheckedChange = { _, _ -> }
//            )
//        }
//    }

}

