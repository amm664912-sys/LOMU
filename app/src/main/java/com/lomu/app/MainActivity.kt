package com.lomu.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LOMUApp()
        }
    }
}

@Composable
fun LOMUApp() {
    var selectedTab by remember { mutableStateOf("الرئيسية") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            Text(
                text = "LOMU",
                color = Color.White,
                fontSize = 30.sp,
                modifier = Modifier.padding(20.dp)
            )

            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "مرحباً بك في LOMU",
                    color = Color.White,
                    fontSize = 22.sp
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.DarkGray)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                listOf("الرئيسية", "اكتشف", "إضافة", "الرسائل", "حسابي")
                    .forEach { tab ->
                        TextButton(onClick = { selectedTab = tab }) {
                            Text(
                                text = tab,
                                color = if (selectedTab == tab)
                                    Color.White else Color.LightGray
                            )
                        }
                    }
            }
        }
    }
}
