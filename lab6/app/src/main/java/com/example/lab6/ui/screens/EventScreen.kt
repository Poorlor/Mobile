package com.example.lab6.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EventScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFEF7FF))
            .statusBarsPadding()
    ) {
        EventCard()
    }
}

@Composable
fun EventCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.Blue),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.offset(y = 3.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "15",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.25.sp,
                        lineHeight = 28.sp
                    )
                    Text(
                        text = "МАР",
                        color = Color.White,
                        fontSize = 12.sp,
                        letterSpacing = 0.25.sp,
                        lineHeight = 16.sp
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Встреча с командой",
                    color = Color(0xFF49454F),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.25.sp,
                    lineHeight = 24.sp
                )
                Text(
                    text = "15:00 - 16:30 • Конференц-зал",
                    color = Color(0xFF808080),
                    fontSize = 14.sp,
                    letterSpacing = 0.25.sp,
                    lineHeight = 24.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Обсуждение нового проекта и планирование задач...",
                    color = Color(0xFF49454F),
                    fontSize = 12.sp,
                    letterSpacing = 0.15.sp,
                    lineHeight = 14.sp
                )
            }
        }
    }
}
