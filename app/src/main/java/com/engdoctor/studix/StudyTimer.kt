
package com.engdoctor.studix

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun StudyTimer() {
    var seconds by remember { mutableIntStateOf(0) }
    var running by remember { mutableStateOf(false) }

    LaunchedEffect(running) {
        while (running) {
            delay(1000)
            seconds++
        }
    }

    val hours = seconds / 3600
    val minutes = (seconds % 3600) / 60
    val remainingSeconds = seconds % 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0B14))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "STUDIX TIMER",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(45.dp))

        Text(
            text = String.format(
                "%02d:%02d:%02d",
                hours,
                minutes,
                remainingSeconds
            ),
            color = Color(0xFF19A7FF),
            fontSize = 46.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(35.dp))

        Button(
            onClick = { running = !running },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF7655FF)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (running) "PAUSE" else "START")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                running = false
                seconds = 0
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("RESET", color = Color.White)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (running) "Focus mode is active" else "Ready to study?",
            color = Color.LightGray,
            fontSize = 14.sp
        )
    }
}
