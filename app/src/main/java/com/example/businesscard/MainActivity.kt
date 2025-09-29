package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCard ()
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Фото профиля
        Image(
            painter = painterResource(id = R.drawable.profile), // картинку кладёшь в res/drawable
            contentDescription = "Profile photo",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Имя и группа
        Text("Иванов Иван", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Группа: CS-404", fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(12.dp))

        // Email
        Text("ivanov@example.com", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(20.dp))

        // Доп. информация
        Text("Хобби: программирование, футбол", fontSize = 14.sp)
        Text("“Учись сегодня — лидируй завтра”", fontSize = 14.sp, fontWeight = FontWeight.Light)
    }
}
