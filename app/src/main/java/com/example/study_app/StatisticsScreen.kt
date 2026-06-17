package com.example.study_app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatisticsScreen(
    tasks: List<Task>,
    onBackClick: () -> Unit
) {

    val total = tasks.size

    val completed = tasks.count {
        it.isCompleted
    }

    val pending = tasks.count {
        !it.isCompleted
    }

    val high = tasks.count {
        it.priority == "High"
    }

    val medium = tasks.count {
        it.priority == "Medium"
    }

    val low = tasks.count {
        it.priority == "Low"
    }

    val productivity =
        if (total > 0)
            (completed.toFloat() / total * 100).toInt()
        else
            0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Statistics Dashboard",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Total Tasks: $total",
            fontSize = 20.sp
        )

        Text(
            text = "Completed Tasks: $completed",
            fontSize = 20.sp
        )

        Text(
            text = "Pending Tasks: $pending",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Productivity: $productivity%",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LinearProgressIndicator(
            progress = {
                if (total > 0)
                    completed.toFloat() / total
                else
                    0f
            },
            color = Color.Green,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = when {
                productivity >= 80 -> "Excellent Work!"
                productivity >= 50 -> "Keep Going!"
                else -> "You Can Do Better!"
            },
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Priority Analysis",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "High Priority Tasks: $high",
            color = Color.Red,
            fontSize = 18.sp
        )

        Text(
            text = "Medium Priority Tasks: $medium",
            color = Color(0xFFFFA500),
            fontSize = 18.sp
        )

        Text(
            text = "Low Priority Tasks: $low",
            color = Color.Green,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(45.dp))


        Button(
            onClick = {
                onBackClick()
            }
        ) {
            Text("Back")
        }
    }
}
