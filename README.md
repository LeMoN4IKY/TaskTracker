# TaskTracker (Room 3 + MVVM + Clean Architecture)

Современное офлайн-приложение для управления задачами на Android. Реализовано на базе **Jetpack Compose** и локальной базы данных **Room 3** с соблюдением принципов **Clean Architecture** и **SOLID**.

<p>
  <img src="screenshots/tasks.png" height="540" alt="Список задач">
  <img src="screenshots/create-task.png" height="540" alt="Создание задачи">
</p>

## Функциональность

* **Реактивный список задач:** автоматическое обновление UI в реальном времени при любых изменениях в базе данных через Kotlin `Flow`.
* **Аналитика и прогресс:** динамический подсчёт общих и выполненных задач с визуализацией на кольцевом индикаторе прогресса (`CircularProgressIndicator`).
* **Создание и валидация:** добавление новых задач с выбором приоритета (*Высокий*, *Средний*, *Низкий*) и проверкой заполнения обязательных полей.
* **Управление статусами и удаление:** быстрая отметка выполнения задачи с зачёркиванием заголовка и безопасное удаление с защитой от двойных нажатий.
* **Поиск и комбинированная фильтрация:** живой поиск по названию без учёта регистра и фильтрация по статусу (*Все*, *Активные*, *Выполненные*) или приоритету через отдельный `UseCase`.

## Стек технологий и архитектура

* **Язык:** Kotlin
* **UI:** Jetpack Compose (Material 3, Navigation Compose, кастомные формы `GenericShape`)
* **Асинхронность и реактивность:** Kotlin Coroutines, `Flow`, `StateFlow` / `MutableStateFlow`, `viewModelScope`
* **Локальная база данных:** Room 3 (`@Entity`, `@Dao`, `@Database`, KSP)
* **Архитектура:** MVVM + Clean Architecture (разделение на слои `data`, `domain`, `presentation` с маппингом моделей)
* **Паттерны и принципы:** Repository Pattern, Singleton, Use Cases, Dependency Inversion (`ViewModelProvider.Factory`), SOLID, DRY

## Структура проекта

```text
com.example.tasktracker
├── data/                   # Слой данных: Entity, DAO, синглтон AppDatabase, реализация репозитория и маппинг
├── domain/                 # Бизнес-логика: чистая модель TaskModel, интерфейс ITaskRepository, UseCase фильтрации
└── presentation/           # Слой представления: TaskViewModel, навигация Controller, экраны Compose и UI-компоненты
```

## Запуск проекта

1. Склонируйте репозиторий:
   ```bash
   git clone https://github.com/LeMoN4IKY/TaskTracker.git
   ```
2. Откройте проект в **Android Studio**.
3. Дождитесь синхронизации **Gradle** и запустите приложение на эмуляторе или физическом устройстве (Android 8.0+).
