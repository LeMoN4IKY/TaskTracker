package com.example.tasktracker.presentation.view

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.tasktracker.presentation.viewModel.TaskViewModel

@Composable
fun AddScreen(taskViewModel: TaskViewModel, controller: NavController) {
    var textFieldInput2 by rememberSaveable { mutableStateOf("") }
    var textFieldInput by rememberSaveable { mutableStateOf("") }
    var priory by rememberSaveable { mutableStateOf("") }
    val isAdd by taskViewModel.isAdd.collectAsStateWithLifecycle()

    var errorMessageAdd by rememberSaveable {mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { controller.popBackStack() },
                    modifier = Modifier.size(40.dp),
                    contentPadding = PaddingValues(0.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color(0xFFE1E0FA)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Назад",
                        tint = Color(0xFF2A15C0),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(Modifier.width(20.dp))

                Text(
                    text = "Назад",
                    color = Color(0xFF2A15C0),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 1.sp
                )
            }

            Spacer(Modifier.height(12.dp))

            // шапка с  волной и чеклистом
            AddTaskHeader()

            Spacer(Modifier.height(20.dp))

            Column(modifier = Modifier.padding(horizontal = 15.dp)) {
                DryTextField(
                    textFieldInput,
                    onValueChange = { textFieldInput = it },
                    text = "Новая задача",
                    modifier = Modifier.fillMaxWidth().height(60.dp)
                )

                Spacer(Modifier.height(15.dp))

                DryTextField(
                    value = textFieldInput2,
                    onValueChange = { textFieldInput2 = it },
                    text = "Описание",
                    modifier = Modifier.fillMaxWidth().height(80.dp)
                )

                Spacer(Modifier.height(25.dp))

                Text(
                    text = "Приоритет",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 27.sp,
                    color = Color.Black
                )

                Spacer(Modifier.height(17.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ButtonPrioryDry(
                        onClick = { priory = "Низкий" },
                        modifier = if (priory == "Низкий") {
                            Modifier.border(1.dp, Color(0xFF279147), RoundedCornerShape(16.dp))
                        } else Modifier,
                        containerColor = if (priory == "Низкий") Color(0xFFBBEBC8) else Color.White,
                        colorBackground = Color(0xFFE1F6E3),
                        colorTint = Color(0xFF057327),
                        text = "Низкий"
                    )

                    ButtonPrioryDry(
                        onClick = { priory = "Средний" },
                        modifier = if (priory == "Средний") {
                            Modifier.border(1.dp, Color(0xFFD39818), RoundedCornerShape(16.dp))
                        } else Modifier,
                        containerColor = if (priory == "Средний") Color(0xFFFFE08A) else Color.White,
                        colorBackground = Color(0xFFFEECB2),
                        colorTint = Color(0xFFB67B04),
                        text = "Средний"
                    )

                    ButtonPrioryDry(
                        onClick = { priory = "Высокий" },
                        modifier = if (priory == "Высокий") {
                            Modifier.border(1.dp, Color(0xFFDF3C36), RoundedCornerShape(16.dp))
                        } else Modifier,
                        containerColor = if (priory == "Высокий") Color(0xFFFFC4C1) else Color.White,
                        colorBackground = Color(0xFFFEE3DF),
                        colorTint = Color(0xFFC50604),
                        text = "Высокий"
                    )
                }

                Spacer(Modifier.height(30.dp))
                if(errorMessageAdd){
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                        .shadow(
                            elevation = 5.dp,
                            shape = RoundedCornerShape(16.dp),
                            clip = false,
                            ambientColor = Color(0xFFA0AAC7),
                            spotColor = Color(0xFF7380AB)
                        )
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Red),
                        contentAlignment = Alignment.Center)
                    {
                        Text("Заполните текст во всех полях", color = Color.White)
                    }
                }
            }
        }


        Button(
            onClick = {
                if (textFieldInput.isNotBlank() && textFieldInput2.isNotBlank() && priory != "") {
                    taskViewModel.addTask(
                        textFieldInput,
                        textFieldInput2,
                        priory,
                        onSuccess = {
                            priory = ""
                            textFieldInput = ""
                            textFieldInput2 = ""
                        }
                    )
                    errorMessageAdd = false
                }
                else{
                    errorMessageAdd = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, end = 15.dp, top = 12.dp, bottom = 12.dp)
                .height(55.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                disabledContainerColor = Color.Blue,
                contentColor = Color.White,
                disabledContentColor = Color.White
            )
        ) {
            if (!isAdd) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Done,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(27.dp)
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = "Сохранить задачу",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            } else {
                CircularProgressIndicator(strokeWidth = 2.dp, color = Color.White)
            }
        }
    }
}
