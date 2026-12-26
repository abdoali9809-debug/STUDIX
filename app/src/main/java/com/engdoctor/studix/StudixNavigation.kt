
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

@Composable
fun StudixApp() {
    var currentScreen by remember { mutableStateOf("Home") }

    Scaffold(
        containerColor = StudixBackground,
        bottomBar = {
            NavigationBar(
                containerColor = StudixSurface
            ) {
                val screens = listOf(
                    "Home",
                    "Timer",
                    "Subjects",
                    "More"
                )

                val icons = listOf("⌂", "◷", "▤", "•••")

                screens.forEachIndexed { index, screen ->
                    NavigationBarItem(
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen },
                        icon = {
                            Text(
                                text = icons[index],
                                fontSize = 20.sp
                            )
                        },
                        label = {
                            Text(screen)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = StudixBlue,
                            selectedTextColor = StudixBlue,
                            indicatorColor = Color(0xFF30264F),
                            unselectedIconColor = StudixMuted,
                            unselectedTextColor = StudixMuted
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (currentScreen) {
                "Home" -> HomeScreen(
                    onTimer = { currentScreen = "Timer" },
                    onSubjects = { currentScreen = "Subjects" }
                )

                "Timer" -> StudyTimer()

                "Subjects" -> SubjectScreen()

                "More" -> MoreScreen(
                    onNavigate = { currentScreen = it }
                )

                "Statistics" -> PlaceholderScreen("Statistics")

                "Groups" -> PlaceholderScreen("Study Groups")

                "Leaderboard" -> PlaceholderScreen("Leaderboard")
            }
        }
    }
}

@Composable
fun HomeScreen(
    onTimer: () -> Unit,
    onSubjects: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StudixBackground)
            .padding(22.dp)
    ) {
        Text(
            text = "STUDIX",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = "Study smarter. Achieve more.",
            color = StudixMuted,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "Welcome back!",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Ready to make today count?",
            color = StudixMuted,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = StudixSurface
            ),
            shape = RoundedCornerShape(22.dp)
        ) {
            Column(
                modifier = Modifier.padding(22.dp)
            ) {
                Text(
                    text = "Today's study time",
                    color = StudixMuted
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "00:00:00",
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Start your first study session",
                    color = StudixBlue
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onTimer,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = StudixPurple
            ),
            shape = RoundedCornerShape(15.dp)
        ) {
            Text(
                text = "START STUDYING",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedButton(
            onClick = onSubjects,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text(
                text = "MY SUBJECTS",
                color = Color.White
            )
        }
    }
}

@Composable
fun MoreScreen(
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StudixBackground)
            .padding(22.dp)
    ) {
        Text(
            text = "Explore STUDIX",
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        listOf(
            "Statistics",
            "Groups",
            "Leaderboard"
        ).forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = StudixSurface
                ),
                shape = RoundedCornerShape(16.dp),
                onClick = { onNavigate(item) }
            ) {
                Text(
                    text = item,
                    color = Color.White,
                    fontSize = 17.sp,
                    modifier = Modifier.padding(22.dp)
                )
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StudixBackground),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$title\nComing soon",
            color = Color.White,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
