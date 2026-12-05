package com.example.tasktracker.presentation.view

import android.R.attr.onClick
import android.R.attr.text
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ButtonDry(onClick:() -> Unit, modifier: Modifier = Modifier,
              containerColor: Color,
              contentColor: Color,
              disabledContainerColor: Color,
              disabledContentColor: Color,
              text: @Composable ()-> Unit){
    Button(onClick = {onClick()}, modifier = modifier.shadow(
        elevation = 4.dp,
        shape = RoundedCornerShape(50),
        clip = false,
        ambientColor = Color(0xFF8D95BE).copy(alpha = 0.32f),
        spotColor = Color(0xFF505A9E).copy(alpha = 0.42f)
    ),
        shape = RoundedCornerShape(17.dp),
        contentPadding = PaddingValues(0.dp),
        border = BorderStroke(1.dp, color = Color.LightGray) ,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = disabledContainerColor,
            disabledContentColor = disabledContentColor,
        )

    )
    {
        text()
    }
}