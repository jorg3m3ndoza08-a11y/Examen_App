package com.example.examen_app.ui.screen.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SocialButton(
    icon: String,
    text: String,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = { },
        modifier = modifier
            .height(48.dp)
            .border(1.dp, Color(0xFFDDDDDD)),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            when (icon) {
                "facebook" -> {
                    Text(
                        text = "f",
                        fontSize = 20.sp,
                        color = Color(0xFF1877F2),
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
                "google" -> {
                    Text(
                        text = "G",
                        fontSize = 18.sp,
                        color = Color(0xFFEA4335),
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
            }
            Text(text = text, fontSize = 14.sp, color = Color.Black)
        }
    }
}