package com.example.study_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.study_app.ui.theme.Study_appTheme
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.room.Room
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = Room.databaseBuilder(
            applicationContext,
            TaskDatabase_backup::class.java,
            "task_database"
        ).build()
        val taskDao = db.taskDao()
        enableEdgeToEdge()
        setContent {
            Study_appTheme {
                var currentScreen by remember{
                    mutableStateOf("home")
                }
                var tasks by remember{
                    mutableStateOf(listOf<Task>())
                }
                if(currentScreen == "home"){

                    HomeScreen(
                        tasks = tasks,
                        onAddTaskClick = {
                            currentScreen = "add"
                        },
                        onTaskChecked = { task, checked ->
                            tasks = tasks.map {
                                if(it == task)
                                    it.copy(isCompleted = checked)
                                else
                                    it
                            }
                        },
                        onDeleteCompleted = {
                            tasks = tasks.filter { !it.isCompleted }
                        },
                        onDeleteTask = { task ->
                            tasks = tasks.filter { it != task }
                        },
                        onStatisticsClick = {
                            currentScreen = "stats"
                        }
                    )
                }
                else if(currentScreen == "add"){

                    AddTaskScreen(
                        onSaveTask = { task ->

                            CoroutineScope(Dispatchers.IO).launch {
                                taskDao.insertTask(task)
                            }

                            tasks = tasks + task
                            currentScreen = "home"
                        }
                    )
                }
                else{

                    StatisticsScreen(
                        tasks = tasks,
                        onBackClick = {
                            currentScreen = "home"
                        }
                    )

                }
            }
        }
    }
}

@Composable
fun HomeScreen(tasks: List<Task>,
               onAddTaskClick:()->Unit,
               onTaskChecked: (Task, Boolean) -> Unit,
               onDeleteCompleted:()-> Unit,
               onDeleteTask:(Task)->Unit,
               onStatisticsClick:()->Unit){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "STUDY PLANNER",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onAddTaskClick() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Add Task")
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onDeleteCompleted()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Delete Completed Tasks")
            }
        }
        item {
            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { onStatisticsClick() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Statistics")
            }
        }

        if (tasks.isEmpty()) {

            item {
                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "No tasks yet",
                    textAlign = TextAlign.Center
                )
            }

        } else {

            items(tasks) { task ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 18.dp)
                        .combinedClickable(
                            onClick = {},
                            onLongClick = {
                                if (!task.isCompleted) {
                                    onDeleteTask(task)
                                }
                            }
                        ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 9.dp
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = { checked ->
                                onTaskChecked(task, checked)
                            }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = task.subject,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Blue
                        )
                    }

                    Column(
                        modifier = Modifier
                            .padding(18.dp)
                    ) {

                        Text(
                            text = "Priority: ${task.priority}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(9.dp))

                        Text(
                            text = "Deadline: ${task.deadline}",
                            fontSize = 18.sp,
                            color = Color.Red
                        )

                        Spacer(modifier = Modifier.height(9.dp))

                        Text(
                            text = "Description: ${task.description}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(9.dp))

                        Text(
                            text = if (task.isCompleted)
                                "Status: Completed "
                            else
                                "Status: Pending "
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    Study_appTheme{
        HomeScreen(
            tasks = listOf(),
            onAddTaskClick = {},
            onTaskChecked = { _, _ -> },
            onDeleteCompleted = {},
            onDeleteTask = {},
            onStatisticsClick = {}
        )
    }
}


