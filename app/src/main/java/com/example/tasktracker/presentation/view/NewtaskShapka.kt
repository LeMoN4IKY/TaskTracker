package com.example.tasktracker.presentation.view

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//  иллюстрация и фон шапки рисуются средствами Compose.
@Composable
fun AddTaskHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 132.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val width = size.width
            val height = size.height
            val wave = Path().apply {
                moveTo(0f, height * 0.48f)
                cubicTo(
                    width * 0.16f, height * 0.06f,
                    width * 0.35f, height * 0.43f,
                    width * 0.53f, height * 0.26f
                )
                cubicTo(
                    width * 0.71f, height * 0.09f,
                    width * 0.90f, -height * 0.11f,
                    width, height * 0.18f
                )
                lineTo(width, height * 0.79f)
                cubicTo(
                    width * 0.85f, height * 1.08f,
                    width * 0.69f, height * 0.74f,
                    width * 0.53f, height * 0.86f
                )
                cubicTo(
                    width * 0.36f, height * 0.98f,
                    width * 0.15f, height * 1.05f,
                    0f, height * 0.82f
                )
                close()
            }

            drawPath(
                path = wave,
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFFE9E6FC), Color(0xFFDEDBF8), Color(0xFFECE9FF))
                )
            )
        }

        Text(
            text = "Новая\nзадача",
            modifier = Modifier.padding(start = 15.dp, end = 132.dp, top = 12.dp, bottom = 12.dp),
            color = Color(0xFF171429),
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 36.sp
        )

        Canvas(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 12.dp)
                .size(width = 120.dp, height = 124.dp)
        ) {
            scale(
                scaleX = size.width / 120f,
                scaleY = size.height / 124f,
                pivot = Offset.Zero
            ) {
                rotate(-17f, pivot = Offset(49f, 68f)) {
                    drawRoundRect(
                        color = Color(0xFFB6AFFB),
                        topLeft = Offset(8f, 37f),
                        size = Size(77f, 63f),
                        cornerRadius = CornerRadius(10f)
                    )
                }

                rotate(21f, pivot = Offset(77f, 78f)) {
                    drawRoundRect(
                        color = Color(0xFFB9B0F8),
                        topLeft = Offset(42f, 46f),
                        size = Size(69f, 65f),
                        cornerRadius = CornerRadius(10f)
                    )
                }

                rotate(15f, pivot = Offset(61f, 62f)) {
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF6141F6), Color(0xFF3B27BC)),
                            startY = 24f,
                            endY = 101f
                        ),
                        topLeft = Offset(30f, 24f),
                        size = Size(61f, 77f),
                        cornerRadius = CornerRadius(11f)
                    )

                    repeat(3) { index ->
                        val y = 44f + index * 17f
                        val checkmark = Path().apply {
                            moveTo(40f, y)
                            lineTo(44f, y + 4f)
                            lineTo(50f, y - 3f)
                        }

                        drawPath(
                            path = checkmark,
                            color = Color.White,
                            style = Stroke(width = 2.8f, cap = StrokeCap.Round)
                        )

                        drawLine(
                            color = Color.White,
                            start = Offset(56f, y),
                            end = Offset(80f, y),
                            strokeWidth = 2.8f,
                            cap = StrokeCap.Round
                        )
                    }
                }

                val rayColor = Color(0xFF4F35E5)
                drawLine(rayColor, Offset(95f, 16f), Offset(98f, 6f), 3.5f, StrokeCap.Round)
                drawLine(rayColor, Offset(104f, 21f), Offset(112f, 12f), 3.5f, StrokeCap.Round)
                drawLine(rayColor, Offset(109f, 29f), Offset(118f, 27f), 3.5f, StrokeCap.Round)
            }
        }
    }
}