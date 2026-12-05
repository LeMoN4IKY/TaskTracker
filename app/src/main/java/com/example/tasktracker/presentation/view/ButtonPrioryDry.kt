package com.example.tasktracker.presentation.view

import android.R.attr.text
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.OutlinedFlag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ButtonPrioryDry(onClick:()-> Unit, modifier: Modifier = Modifier, containerColor: Color,
                    colorBackground: Color, colorTint: Color, text: String)
{
    Button(
        onClick = { onClick() }, modifier.size(130.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(16.dp),
                clip = false,
                ambientColor = Color(0xFFA0AAC7),
                spotColor = Color(0xFF7380AB)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor
        )
    )
    {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Box(
                Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(colorBackground),
                contentAlignment = Alignment.Center
            )
            {
                Icon(
                    imageVector = Icons.Outlined.OutlinedFlag,
                    contentDescription = null,
                    tint = colorTint,
                    modifier = Modifier.size(30.dp)
                )

            }

            Spacer(Modifier.height(5.dp))

            Text(text , color = Color.Black, fontWeight = FontWeight.Medium)
        }
    }
}