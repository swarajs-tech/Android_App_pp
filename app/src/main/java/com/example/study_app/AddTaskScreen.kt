package com.example.study_app

import android.provider.SyncStateContract.Helpers.update
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun AddTaskScreen(){
    var subject by remember{ mutableStateOf("") }
    var deadline by remember { mutableStateOf("")}
    LazyColumn() {
        item {
            Text("Add New Task")
        }
        item {
            Text("Subject")
            OutlinedTextField(
                value = subject,
                onValueChange = {subject=it},
                label = {Text("Enter Subject (eg. Maths)")},
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
        }
        item{
            Text("Deadline")
            OutlinedTextField(
                value = deadline,
                onValueChange = {deadline = it},
                label = {Text("Enter Deadline")},
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
        }
        item {
            Button(
                onClick ={}
            ) {
                Text("Save")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun AddTaskScreenPreview(){
    AddTaskScreen()
}