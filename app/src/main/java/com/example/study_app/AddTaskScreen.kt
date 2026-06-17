package com.example.study_app

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.Color


@Composable
fun AddTaskScreen(onSaveTask:(Task)-> Unit){
    var priority by remember { mutableStateOf("Medium") }
    var subject by remember{ mutableStateOf("") }
    var deadline by remember { mutableStateOf("")}
    var description by remember { mutableStateOf("")}
    var tasks by remember { mutableStateOf("")}
    LazyColumn(
        modifier = Modifier.fillMaxWidth().padding(32.dp)
    ) {
        item {
            Spacer(modifier= Modifier.height(16.dp))
            Text(
                text="Add New Task",
                style= MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier= Modifier.fillMaxSize()
                )
        }
        item{
            Spacer(modifier= Modifier.height(64.dp))
            Text(text="Priority",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold)
            Row{
                Button(
                    onClick =  {priority = "High"},
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (priority == "High") Color.DarkGray
                            else Color.Red)
                ){Text(text="High")}

                Spacer(modifier = Modifier.width(18.dp))

                Button(
                    onClick =  {priority = "Medium"},
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (priority == "Medium") Color.DarkGray
                            else Color.Blue)
                ){Text(text="Medium")}
                Spacer(modifier = Modifier.width(18.dp))
                Button(
                    onClick =  {priority = "Low"},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (priority == "Low") Color.DarkGray
                        else Color.Green)
                ){Text(text="Low")}
            }
        }
        item {
            Spacer(modifier= Modifier.height(18.dp))
            Text(text="Subject",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = subject,
                onValueChange = {subject=it},
                label = {Text("Enter Subject (eg. Maths)")},
                modifier = Modifier.fillMaxWidth().padding(32.dp)
            )
        }
        item{
            Spacer(modifier= Modifier.height(16.dp))
            Text(text="Deadline",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = deadline,
                onValueChange = {deadline = it},
                label = {Text("Enter Deadline(eg. 1 Jan)")},
                modifier = Modifier.fillMaxWidth().padding(32.dp)
            )
        }
        item{
            Spacer(modifier= Modifier.height(16.dp))
            Text(text="Description",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = description,
                onValueChange = {description = it},
                label = {Text("Enter Description(eg. Please Select Me)")},
                modifier = Modifier.fillMaxWidth().padding(32.dp)
            )
        }
        item {
            Spacer(modifier= Modifier.height(16.dp))
            Button(
                onClick ={
                    onSaveTask(Task(
                        priority = priority,
                        subject=subject,
                        deadline = deadline,
                        description = description
                    ))
                }
            ) {
                Text(text="                              Save",
                    modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun AddTaskScreenPreview(){
    AddTaskScreen(
        onSaveTask = {}
    )
}