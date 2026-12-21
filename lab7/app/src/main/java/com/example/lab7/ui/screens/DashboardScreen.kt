package com.example.lab7.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextGeometricTransform
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab7.R
import com.example.lab7.ui.theme.*

@Composable
fun DashboardScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(31.dp))
                .background(DashboardBackground)
                .verticalScroll(rememberScrollState())
        ) {
            DashboardHeader()
            CasesCard()
            Spacer(modifier = Modifier.height(17.dp))
            Statistics()
            Spacer(modifier = Modifier.height(37.dp))
            SymptomCard("ASYMPTOMATIC", "1 778")
            Spacer(modifier = Modifier.height(9.dp))
            SymptomCard("SYMPTOMATIC", "370")
            Spacer(modifier = Modifier.height(44.dp))
        }
    }
}

@Composable
private fun DashboardHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(216.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.world_map),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxWidth()
                .height(214.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 26.dp)
                .offset(y = 23.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_menu),
                contentDescription = "Menu",
                tint = Color.White,
                modifier = Modifier
                    .offset(y = -5.dp)
                    .size(26.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = "Profile",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(29.dp)
                    .clip(CircleShape)
            )
        }

        Text(
            text = "Corona Dash",
            color = Color.White,
            fontSize = 18.sp,
            lineHeight = 22.sp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 69.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 70.dp, end = 36.dp)
                .offset(y = 139.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "GLOBAL",
                color = DashboardRed,
                fontSize = 15.sp,
                lineHeight = 18.sp
            )
            Spacer(modifier = Modifier.width(24.dp))
            Text(
                text = "RUSSIA",
                color = DashboardGray,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                modifier = Modifier.offset(y = 2.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_refresh),
                    contentDescription = "Refresh",
                    tint = DashboardRed,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
private fun CasesCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 26.dp, end = 24.dp)
            .height(195.dp),
        shape = RoundedCornerShape(33.dp),
        colors = CardDefaults.cardColors(containerColor = GraphBackground)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(33.dp))
                    .background(CasesBackground)
                    .padding(start = 43.dp, top = 30.dp, bottom = 29.dp)
            ) {
                Text(
                    text = "CORONAVIRUS\nCASES:",
                    color = Color(0xFFA8A2A2),
                    fontSize = 11.sp,
                    lineHeight = 12.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .width(28.dp)
                        .height(3.dp)
                        .background(DashboardRed)
                )
                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "1 838 458",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 32.sp,
                    style = Typography.bodyLarge.copy(
                        textGeometricTransform = TextGeometricTransform(scaleX = 1.14f)
                    )
                )
            }

            Box(
                modifier = Modifier
                    .width(79.dp)
                    .fillMaxHeight()
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_filters),
                    contentDescription = "Filters",
                    tint = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = 30.dp)
                        .size(25.dp)
                )
                Text(
                    text = "GRAPHS",
                    color = DashboardGray,
                    fontSize = 11.sp,
                    lineHeight = 14.sp,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(x = 8.dp, y = -59.dp)
                        .rotate(-90f)
                )
            }
        }
    }
}

@Composable
private fun Statistics() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 26.dp),
        horizontalArrangement = Arrangement.spacedBy(17.dp)
    ) {
        StatisticCard("DEATHS", "113 329", R.drawable.ic_heart, true)
        StatisticCard("RECOVERED", "421 767", R.drawable.ic_stethoscope)
        StatisticCard("ACTIVE", "1 303 362", R.drawable.ic_chart)
    }
}

@Composable
private fun StatisticCard(
    label: String,
    count: String,
    iconResId: Int,
    highlighted: Boolean = false
) {
    val cardColor = if (highlighted) DashboardRed else Color.White
    val iconColor = if (highlighted) Color.White else DashboardRed
    val labelColor = if (highlighted) Color(0xFFF886A2) else Color(0xFFC1BFC1)
    val numberColor = if (highlighted) Color.White else DashboardBackground
    val moreColor = if (highlighted) Color(0xFFB91C40) else Color(0xFF919191)

    Card(
        modifier = Modifier
            .width(149.dp)
            .height(230.dp),
        shape = RoundedCornerShape(33.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 24.dp, end = 15.dp, top = 24.dp, bottom = 32.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    painter = painterResource(id = iconResId),
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(36.dp)
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_more),
                    contentDescription = null,
                    tint = moreColor,
                    modifier = Modifier
                        .offset(y = 2.dp)
                        .size(18.dp)
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = if (highlighted) 0.dp else 4.dp)
            ) {
                Text(
                    text = label,
                    color = labelColor,
                    fontSize = 11.sp,
                    lineHeight = 14.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = count,
                    color = numberColor,
                    fontSize = if (count.length > 7) 17.sp else 18.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 22.sp,
                    maxLines = 1,
                    style = Typography.bodyLarge.copy(
                        textGeometricTransform = TextGeometricTransform(
                            scaleX = if (count.length > 7) 1.0f else 1.14f
                        )
                    )
                )
            }
        }
    }
}

@Composable
private fun SymptomCard(label: String, count: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 28.dp)
            .height(71.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = DashboardBackground),
        border = BorderStroke(1.dp, Color(0xFF3B383B))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 28.dp, end = 35.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(27.dp)
                    .background(Color(0xFF312F31), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "i",
                    color = Color(0xFF716E71),
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 20.sp
                )
            }
            Spacer(modifier = Modifier.width(18.dp))
            Text(
                text = label,
                color = Color.White,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = count,
                color = DashboardRed,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 411, heightDp = 890)
@Composable
private fun PreviewDashboard() {
    Lab7Theme {
        DashboardScreen()
    }
}
