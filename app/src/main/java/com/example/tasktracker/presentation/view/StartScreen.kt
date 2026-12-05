package com.example.tasktracker.presentation.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tasktracker.domain.FilterAndSearch
import com.example.tasktracker.domain.ITaskRepository
import com.example.tasktracker.presentation.viewModel.TaskViewModel

@Composable
fun StartScreen(taskViewModel: TaskViewModel){
    var search by rememberSaveable { mutableStateOf("") }

    val task by taskViewModel.task.collectAsStateWithLifecycle()
    val isDel by taskViewModel.isDel.collectAsStateWithLifecycle()
    val isLoading by taskViewModel.isLoading.collectAsStateWithLifecycle()
    val isUpdate by taskViewModel.isUpdate.collectAsStateWithLifecycle()
    var dropOpen by rememberSaveable {mutableStateOf(false) }
    var filterText by rememberSaveable {mutableStateOf("Все") }

    val FilterAndSearch = remember { FilterAndSearch() }
    val FilterList = FilterAndSearch.filter(task, search, filterText)

    val progress = if (task.isNotEmpty()){
        task.count{it.isDone}.toFloat()/task.size.toFloat()
    }else{
        0f
    }


    val isPrioritySelected = filterText in listOf("Высокий", "Средний", "Низкий")
    val isButtonHighlighted = !dropOpen && isPrioritySelected


    val bgColor = if (isButtonHighlighted) Color(0xFFD3C9FD) else Color(0xFFF4F3FD)
    val txtColor = if (isButtonHighlighted) Color(0xFF3616D8) else Color.Black




    val WaveCardShape = GenericShape { size, _ ->
        val r = size.height * 0.22f        // Радиус закругления всех 4 углов
        val waveDrop = size.height * 0.18f // Насколько левая часть ниже правой волны

        // 1. Ставим ручку слева чуть ниже верхнего левого угла
        moveTo(0f, waveDrop + r)

        // 2. Закругляем верхний левый угол
        quadraticTo(0f, waveDrop, r, waveDrop)

        // 3. Ведём прямую линию до середины карточки
        lineTo(size.width * 0.45f, waveDrop)

        // 4. Плавно поднимаем волну вверх к правому краю (кривая Безье)
        cubicTo(
            x1 = size.width * 0.65f, y1 = waveDrop,
            x2 = size.width * 0.72f, y2 = 0f,
            x3 = size.width - r, y3 = 0f
        )

        // 5. Закругляем верхний правый угол
        quadraticTo(size.width, 0f, size.width, r)

        // 6. Ведём вниз и закругляем нижний правый угол
        lineTo(size.width, size.height - r)
        quadraticTo(size.width, size.height, size.width - r, size.height)

        // 7. Ведём влево и закругляем нижний левый угол
        lineTo(r, size.height)
        quadraticTo(0f, size.height, 0f, size.height - r)

        close() // Замыкаем контур
    }

    Box(Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {

                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(color = Color(0xFF3B1CD8)),
                            contentAlignment = Alignment.Center
                        )
                        {
                            Icon(
                                imageVector = Icons.Default.Checklist,
                                tint = Color.White,
                                contentDescription = null,
                                modifier = Modifier.size(30.dp)
                            )

                        }

                        Spacer(Modifier.width(15.dp))

                        Text(
                            "TaskTracker",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )

                    }
                    Spacer(Modifier.height(15.dp))
                    Text(
                        "Мои задачи",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp
                    )


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(125.dp)
                            .clip(WaveCardShape) // Применяем нашу волнистую форму
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(Color(0xFF4F46E5), Color(0xFF312E81))
                                )
                            )
                    ) {
                        // Декоративный полупрозрачный круг справа
                        Box(
                            modifier = Modifier
                                .size(160.dp)
                                .align(Alignment.CenterEnd)
                                .offset(x = 30.dp, y = 10.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.07f))
                        )


                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(start = 20.dp, end = 20.dp, top = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column()
                            {
                                Text(
                                    "${task.size}",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 35.sp,
                                    lineHeight = 1.sp
                                )
                                Text(
                                    "Всего задач",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    lineHeight = 1.sp
                                )

                            }

                            VerticalDivider(
                                thickness = 1.dp,
                                color = Color.White,
                                modifier = Modifier.height(35.dp)
                            )

                            Column()
                            {
                                Text(
                                    "${task.count { it.isDone }}",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 35.sp,
                                    lineHeight = 1.sp
                                )
                                Text(
                                    "Выполнено",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    lineHeight = 1.sp
                                )

                            }

                            Box(Modifier.size(90.dp), contentAlignment = Alignment.Center)
                            {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                )
                                {
                                    Icon(
                                        imageVector = Icons.Default.Done,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(30.dp)
                                    )

                                    Text(
                                        "${(progress * 100).toInt()}%", color = Color.White
                                    )
                                }
                                CircularProgressIndicator(
                                    strokeWidth = 10.dp,
                                    modifier = Modifier.size(89.dp),
                                    color = Color.White,
                                    progress = { progress },
                                    trackColor = Color.White.copy(alpha = 0.3f),
                                    strokeCap = StrokeCap.Round
                                )
                            }

                        }


                    }
                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        placeholder = {
                            Text(
                                "Поиск по названию...",
                                color = Color.Gray,
                                fontSize = 14.sp,
                                lineHeight = 12.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Color.Black,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        textStyle = TextStyle(fontSize = 14.sp, lineHeight = 14.sp),
                        shape = RoundedCornerShape(15.dp),
                        modifier = Modifier.height(47.dp).fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE1E0FA),
                            unfocusedContainerColor = Color(0xFFE1E0FA)
                        )

                    )

                    Spacer(Modifier.height(10.dp))

                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    )
                    {
                        ButtonDry(
                            modifier =
                                Modifier

                                    .height(33.dp)
                                    .weight(0.5f),
                            containerColor = if (filterText == "Все") Color(0xFFD3C9FD) else Color(
                                0xFFF4F3FD
                            ),
                            disabledContainerColor = if (filterText == "Все") Color(0xFFD3C9FD) else Color(
                                0xFFF4F3FD
                            ),
                            contentColor = if (filterText == "Все") Color(0xFF3616D8) else Color.Black,
                            disabledContentColor = if (filterText == "Все") Color(0xFF3616D8) else Color.Black,
                            text = { Text("Все") },
                            onClick = {
                                filterText = "Все"
                            }
                        )

                        ButtonDry(
                            modifier =
                                Modifier
                                    .weight(0.8f)
                                    .height(33.dp),
                            containerColor = if (filterText == "Активные") Color(0xFFD3C9FD) else Color(
                                0xFFF4F3FD
                            ),
                            disabledContainerColor = if (filterText == "Активные") Color(0xFFD3C9FD) else Color(
                                0xFFF4F3FD
                            ),
                            contentColor = if (filterText == "Активные") Color(0xFF3616D8) else Color.Black,
                            disabledContentColor = if (filterText == "Активные") Color(0xFF3616D8) else Color.Black,
                            text = { Text("Активные") },
                            onClick = {
                                filterText = "Активные"
                            }
                        )

                        ButtonDry(
                            modifier =
                                Modifier
                                    .weight(1f)
                                    .height(33.dp),
                            containerColor = if (filterText == "Выполненные") Color(0xFFD3C9FD) else Color(
                                0xFFF4F3FD
                            ),
                            disabledContainerColor = if (filterText == "Выполненные") Color(
                                0xFFD3C9FD
                            ) else Color(
                                0xFFF4F3FD
                            ),
                            contentColor = if (filterText == "Выполненные") Color(0xFF3616D8) else Color.Black,
                            disabledContentColor = if (filterText == "Выполненные") Color(0xFF3616D8) else Color.Black,
                            text = { Text("Выполненные") },
                            onClick = {
                                filterText = "Выполненные"
                            }
                        )

                        Box(Modifier.weight(1f)) {
                            ButtonDry(
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .height(33.dp),
                                containerColor = bgColor,
                                disabledContainerColor = bgColor,
                                disabledContentColor = txtColor,
                                contentColor = txtColor,
                                text = {
                                    Row {
                                        Text("Приоритет")
                                        Icon(
                                            imageVector = Icons.Default.KeyboardArrowDown,
                                            contentDescription = null,

                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }, onClick = {
                                    dropOpen = true
                                }
                            )

                            DropdownMenu(
                                expanded = dropOpen,
                                onDismissRequest = { dropOpen = false },
                                shape = RoundedCornerShape(12.dp),
                                containerColor = Color.White
                            ) {
                                listOf("Высокий", "Средний", "Низкий").forEach { value ->
                                    val isItemSelected = filterText == value
                                    DropdownMenuItem(
                                        modifier = Modifier.background(
                                            if (isItemSelected) Color(0xFFD3C9FD) else Color.Transparent
                                        ),
                                        text = {
                                            Text(
                                                text = value,
                                                color = if (isItemSelected) Color(0xFF3616D8) else Color.Black,
                                                fontWeight = if (isItemSelected) FontWeight.Bold else FontWeight.Normal
                                            )
                                        },
                                        onClick = {
                                            filterText = value
                                            dropOpen = false
                                        }
                                    )
                                }
                            }


                        }
                    }

                    Spacer(Modifier.height(15.dp))
                }
            }

            if (!isLoading) {

                items(FilterList, key = { it.id ?: 0 }) { value ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .shadow(
                                elevation = 5.dp,
                                shape = RoundedCornerShape(16.dp),
                                clip = false,
                                ambientColor = Color(0xFFA5ADC4),
                                spotColor = Color(0xFF7885A7)
                            )
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.White)
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    )
                    {
                        Button(
                            onClick =
                                {

                                    taskViewModel.updateTask(value)
                                },
                            modifier = Modifier.size(25.dp),
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            border = BorderStroke(2.dp, Color.Black),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (value.isDone) Color(0xFF4F46E5) else Color.White
                            )
                        ) {
                            if (value.isDone) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Spacer(Modifier.width(15.dp))
                        Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp))
                        {

                            Text(
                                value.title,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 15.sp,
                                maxLines = 1,
                                textDecoration = if (value.isDone) TextDecoration.LineThrough else TextDecoration.None
                            )

                            Text(
                                value.description,
                                fontSize = 12.sp,
                                lineHeight = 12.sp,
                                maxLines = 1,
                                color = Color.Gray
                            )
                            Box(
                                modifier = Modifier
                                    .height(23.dp)
                                    .width(92.dp)
                                    .clip(RoundedCornerShape(11.dp))
                                    .background(
                                        color = when (value.priority) {
                                            "Высокий" -> Color(0xFFFEDCDA)
                                            "Средний" -> Color(0xFFFEF3C8)
                                            else -> Color(0xFFDCF4E0)
                                        }
                                    )
                                , contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {

                                    Icon(
                                        imageVector = Icons.Default.Circle,
                                        contentDescription = null,
                                        tint = when (value.priority) {
                                            "Высокий" -> {
                                                Color(0xFFE9221A)
                                            }

                                            "Средний" -> {
                                                Color(0xFFD19706)
                                            }

                                            else -> {
                                                Color(0xFF037326)
                                            }
                                        },
                                        modifier = Modifier.size(10.dp)
                                    )
                                    Spacer(Modifier.width(2.dp))

                                    Text(
                                        value.priority, color = when (value.priority) {
                                            "Высокий" -> {
                                                Color(0xFFD41815)
                                            }

                                            "Средний" -> {
                                                Color(0xFFA4640B)
                                            }

                                            else -> {
                                                Color(0xFF0D7026)
                                            }
                                        }
                                    )
                                }
                            }
                        }


                        IconButton(onClick = {
                            taskViewModel.deleteTask(value)
                        })
                        {
                            Icon(
                                imageVector = Icons.Outlined.Delete,
                                contentDescription = "Удалить",
                                tint = Color.Black,
                                modifier = Modifier.size(30.dp)
                            )

                        }


                    }
                }
            } else {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier.size(30.dp),
                        color = Color.Black,
                        strokeWidth = 2.dp
                    )
                }
            }
        }




        if (isDel || isUpdate){
            Box(Modifier
                .fillMaxSize()
                .background(color = Color.Black.copy(alpha = 0.4f))
                .clickable(enabled = false){}, contentAlignment = Alignment.Center)
            {
                CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp)
            }
        }
    }
}