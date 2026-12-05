package com.example.tasktracker.domain

class FilterAndSearch{
    fun filter(tasks: List<TaskModel>, search: String, filter: String): List<TaskModel>
    {
        val searchList = if (search.isNotBlank()){
            tasks.filter { it.title.contains(search, ignoreCase = true) }
        }else{
            tasks
        }

        val chooseList = when(filter){
            "Активные" -> searchList.filter { !it.isDone }
            "Выполненные" -> searchList.filter { it.isDone }
            "Высокий" -> searchList.filter { it.priority == "Высокий" }
            "Средний" -> searchList.filter { it.priority == "Средний" }
            "Низкий" -> searchList.filter { it.priority == "Низкий" }
            else -> searchList
        }
        return chooseList
    }
}