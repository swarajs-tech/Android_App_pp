package com.example.study_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.study_app.ui.theme.Study_appTheme
import androidx.compose.material3.Button


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Study_appTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    HomeScreen(

                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(){
    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(text="Study PLanner")
        Text("No tasks yet")

        Button(
            onClick={}
        ){
            Text("Add Task")
        }
    }
}




@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    Study_appTheme{
        HomeScreen()
    }
}


