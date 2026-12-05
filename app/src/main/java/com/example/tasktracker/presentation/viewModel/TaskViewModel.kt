package com.example.tasktracker.presentation.viewModel


import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tasktracker.domain.ITaskRepository
import com.example.tasktracker.domain.TaskModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: ITaskRepository): ViewModel(){
    private val _task = MutableStateFlow<List<TaskModel>>(emptyList())
    val task: StateFlow<List<TaskModel>> = _task.asStateFlow()

    private val _isAdd = MutableStateFlow<Boolean>(false)
    val isAdd : StateFlow<Boolean> = _isAdd.asStateFlow()

    private val _isDel = MutableStateFlow<Boolean>(false)
    val isDel : StateFlow<Boolean> = _isDel.asStateFlow()

    private val _isUpdate = MutableStateFlow<Boolean>(false)
    val isUpdate : StateFlow<Boolean> = _isUpdate.asStateFlow()

    private val _isLoading = MutableStateFlow<Boolean>(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()


    init {
        loadTask()
    }

    fun loadTask() {
        viewModelScope.launch {
            try {
                Log.i("TaskViewModel", "Загрузка задач - загрузка")
                repository.getAllTask().collect { list ->
                    _task.value = list
                    _isLoading.value = false
                    Log.d("TaskViewModel", "Загрузка задач - успешно") // коллект вечный слушатель, лог нужно писать именно здесь
                }

            }catch (e: Exception){
                Log.e("TaskViewModel", "Загрузка задач - ошибка", e)
                _toastMessage.value = "Ошибка загрузки"
            }
        }
    }

    fun clearToast(){
        _toastMessage.value = null
    }

    fun addTask( title: String,
                 description: String,
                 priority: String,
                 onSuccess: () -> Unit
               ){
        if (_isAdd.value) return
        viewModelScope.launch {
            try {
                Log.i("TaskViewModel", "Добавление задачи - загрузка")
                _isAdd.value = true
                val newTask = TaskModel(title = title.trim(), description = description.trim(), priority = priority)
                repository.insertTask(newTask)
                onSuccess()
                _toastMessage.value = "Задача добавлена"
                Log.d("TaskViewModel", "Добавление задачи - успешно")

            }catch (e: Exception){
                _toastMessage.value = "Ошибка добавления"
                Log.e("TaskViewModel", "Добавление задачи - ошибка", e)

            }finally {
                _isAdd.value = false
            }
        }
    }

    fun updateTask(task: TaskModel){
        if (_isUpdate.value) return
        viewModelScope.launch {
            try {
                Log.i("TaskViewModel", "Обновление задачи - загрузка")
                _isUpdate.value = true
                val newTask = task.copy(isDone = !task.isDone)
                repository.updateTask(newTask)
                _toastMessage.value = "Задача обновлена"
                Log.d("TaskViewModel", "Обновление задачи - Успешно")
            }catch (e: Exception){
                _toastMessage.value = "Ошибка обновления"
                Log.e("TaskViewModel", "Обновление задачи - Ошибка", e)
            }finally {
                _isUpdate.value = false
            }
        }
    }

    fun deleteTask(task: TaskModel){
        if (_isDel.value) return
        viewModelScope.launch {
            try {
                Log.i("TaskViewModel", "Удаление задачи - Загрузка")
                _isDel.value = true
                repository.deleteTask(task)
                _toastMessage.value = "Задача удалена"
                Log.d("TaskViewModel", "Обновление задачи - Успешно")
            }catch (e: Exception){
                _toastMessage.value = "Ошибка удаления"
                Log.e("TaskViewModel", "Обновление задачи - Ошибка", e)
            }finally {
                _isDel.value = false
            }
        }
    }
}