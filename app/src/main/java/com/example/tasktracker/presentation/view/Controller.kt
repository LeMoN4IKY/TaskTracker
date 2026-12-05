package com.example.tasktracker.presentation.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.tasktracker.data.AppDatabase
import com.example.tasktracker.data.TaskRepositoryImpl
import com.example.tasktracker.presentation.viewModel.TaskViewModel

@Composable
fun Controller(){
    val controller = rememberNavController()
    val step1 by controller.currentBackStackEntryAsState()
    val currentScreen = step1?.destination?.route


    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }

    val repository = remember { TaskRepositoryImpl(db.task()) }

    val taskViewModel: TaskViewModel = viewModel(factory = viewModelFactory {
        initializer { TaskViewModel(repository) }
    })

    val toastMessage by taskViewModel.toastMessage.collectAsStateWithLifecycle()

    LaunchedEffect(toastMessage)
    {
        toastMessage?.let { value ->
            Toast.makeText(context, value, Toast.LENGTH_SHORT).show()
            taskViewModel.clearToast()
        }

    }



    Scaffold(
        bottomBar = {
            Column() {
                HorizontalDivider(thickness = 1.dp, color = Color.LightGray, modifier = Modifier.fillMaxWidth())
                NavigationBar(containerColor = Color(0xFFF6F8FD)) {
                    NavigationBarItem(
                        selected = currentScreen == "StartScreen",
                        onClick = {
                            controller.navigate("StartScreen") {
                                popUpTo(controller.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }

                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Checklist,
                                tint = if (currentScreen == "StartScreen") Color(0xFF3B1CD8) else Color.Black,
                                contentDescription = null,
                                modifier = Modifier.size(30.dp)

                            )
                        },
                        label = {
                            if (currentScreen == "StartScreen") Text(
                                "Задачи",
                                color = Color(0xFF3B1CD8)
                            ) else Text("Задачи")
                        }
                    )


                    NavigationBarItem(
                        selected = currentScreen == "AddScreen",
                        onClick = {
                            controller.navigate("AddScreen") {
                                popUpTo(controller.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }

                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Add,
                                tint = if (currentScreen == "AddScreen") Color(0xFF3B1CD8) else Color.Black,
                                contentDescription = null,
                                modifier = Modifier.size(30.dp)

                            )
                        },
                        label = {
                            if (currentScreen == "AddScreen") Text(
                                "Создать",
                                color = Color(0xFF3B1CD8)
                            ) else Text("Создать")
                        }
                    )
                }
            }
        }, modifier = Modifier.background(Color(0xFFF1F7FC))
    ) {innerPadding ->
        NavHost(navController = controller,
            startDestination = "StartScreen",
            Modifier.padding(innerPadding))
        {
            composable(route = "StartScreen"){
                StartScreen(taskViewModel = taskViewModel)
            }

            composable(route = "AddScreen"){
                AddScreen(taskViewModel = taskViewModel, controller = controller)
            }
        }
    }
}