# Kotlin — модуль 3

Один проект Android Studio, один модуль `app`, восемь заданий. Коммиты и публикацию выполняет студент. Методички и будущий отчёт исключены из Git через `.gitignore`.

## Открытие и запуск

1. Android Studio → Open → папка `Module_3` (не `app`).
2. Дождитесь Gradle Sync. Используйте встроенный JDK Android Studio (JBR 21 либо совместимый JDK 17+), SDK 36. При необходимости установите SDK через SDK Manager.
3. Выберите конфигурацию `app` и эмулятор/телефон Android 9 (API 28) или новее. Нажмите Run.
4. На стартовом экране выберите номер задания. Кнопка «Все задания» возвращает в меню.

`local.properties` содержит локальный путь SDK и не включается в Git. На другом компьютере Android Studio создаст его автоматически.

## Файлы и проверка заданий

| № | Основные файлы в `app/src/main/java/com/example/todolist/` | Что проверить и снять |
|---|---|---|
| 1 | `task01/` | Карточки с изображением, заголовком и описанием; начало списка и список после прокрутки. |
| 2 | `ui/theme/`, `app/src/main/res/font/` | Тот же список в светлой и тёмной системной теме; для отчёта также код палитры, Typography и Shape. |
| 3 | `MainActivity.kt` | В Logcat фильтр `tag:Module3Lifecycle`. Запуск, Home/возврат, поворот: записи всех шести методов. |
| 4 | `task04/` | Нажать «Увеличить» несколько раз, снять значение до и после поворота — оно одинаковое. |
| 5 | `task05/` | Экран Home, переход кнопкой на Details, возврат. |
| 6 | `task06/`, `MainActivity.kt` | Compact: одна колонка; Medium и Expanded: две. Использовать планшет/Resizable emulator; один поворот телефона не гарантирует все три класса. |
| 7 | `data/`, `domain/`, `presentation/`, `navigation/`, `di/` | Три задачи из JSON, изменение чекбокса, детали с описанием и статусом, возврат; на широком окне — список и детали рядом. |
| 8 | `app/src/test/`, `app/src/androidTest/` | Зелёные результаты двух unit-тестов и трёх UI-тестов. |

Порог ширины Compact — меньше 600 dp, Medium — от 600 до 839 dp, Expanded — от 840 dp. Используется `calculateWindowSizeClass(this)`; ориентация Activity не зафиксирована.

## Тесты

В Android Studio можно нажать зелёный треугольник рядом с классом `TodoUseCasesTest` (локальные тесты) и `TodoUiTest` (нужен запущенный эмулятор).

Из терминала macOS:

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:assembleDebugAndroidTest
./gradlew :app:connectedDebugAndroidTest
```

На Windows используйте `gradlew.bat`. UI-тесты читают настоящий `assets/todos.json`, открывают TodoApp напрямую и проверяют три задачи, переключение чекбокса и путь List → Detail → List. Unit-тесты используют репозиторий с тестовым источником: проверяют три задачи и переключение статуса с сохранением остальных задач.

## Тема Material Theme Builder (задание 2)

Тема экспортирована программным вызовом оригинального Compose-exporter официального Material Theme Builder из уже скачанного bundle, без браузерного UI. Исходный цвет — `#006A67`. Экспортированные цвета и назначения шести схем сохранены в `Color.kt` и `Theme.kt`; приложение использует стандартные светлую и тёмную схемы. В экспорт адаптированы package, имя `Module3Theme`, подключение `AppTypography` и `AppShapes`. Типографика в `Type.kt` переопределена для локальных шрифтов Google Fonts согласно заданию.

Источник: [официальный Material Theme Builder](https://github.com/material-foundation/material-theme-builder/tree/gh-pages), commit `a0af99fc1e8f4fd5abca4a85371716f95a47b36b`. SHA-256 bundle: `1a8b8b05bab6814fa5a4b235928d3caba2fe54748cfe68299eacc4b76c673a1b`.

Приложение содержит готовые Kotlin-файлы темы. Разовый скрипт экспорта удалён при очистке проекта; для сборки не нужны Node.js или исходники Material Theme Builder. Новых загрузок на этапе завершения темы не выполнялось.

## Шрифт

В `res/font` включены обычное и жирное начертания PT Sans с кириллицей из [Google Fonts](https://github.com/google/fonts/tree/main/ofl/ptsans). Шрифт применяется ко всем стилям Typography; лицензия сохранена в `licenses/PT-Sans-OFL.txt`.

## Поведение состояния

Счётчик хранится в Activity-scoped `CounterViewModel`: поворот его не сбрасывает. При завершении процесса значение может сброситься; сохранение после завершения процесса заданием не требуется.

TodoList читает исходные три задачи из `app/src/main/assets/todos.json`. Изменения статуса хранятся в памяти репозитория и переживают навигацию и поворот благодаря ViewModel. JSON в assets не изменяется; при новом процессе приложение снова читает исходный JSON. Domain не импортирует Android, Data или Presentation; создание реализаций вынесено в `di/TodoViewModelFactory.kt`.

## Скриншоты и отчёт

Присылай скриншоты с номером задания и кратким пояснением состояния. Для задания 3 нужен Logcat, для 8 — результаты запуска тестов. Отчёт затем оформляется по `Module_2/Отчет_М2_ВасильевРА.docx`: титульный лист, ссылка на твой репозиторий, условия заданий 1–8 и реальные скриншоты, вывод. Запуск и скриншоты пользователя пока не выполнены.

## Git

Локальный репозиторий создан и связан с `https://github.com/V3R0ne/Kotlin_Module3.git`. Initial commit содержит конфигурацию проекта и эту инструкцию. Решения заданий нужно коммитить отдельно.

Кэши, результаты сборки, настройки Android Studio, локальный путь SDK, методички и отчёты исключены через `.gitignore`. Лицензию шрифта необходимо сохранить в репозитории вместе со шрифтами.

Команды из Terminal в папке `Module_3`:

```sh
# Задание 1
git add app/src/main/java/com/example/todolist/task01 app/src/main/res/drawable
git commit -m "Task 1: add scrollable card list"

# Задание 2
git add app/src/main/java/com/example/todolist/ui/theme app/src/main/res/font licenses
git commit -m "Task 2: apply Material Theme Builder export and Google Fonts"

# Задание 3 и общий экран выбора заданий
git add app/src/main/java/com/example/todolist/MainActivity.kt
git commit -m "Task 3: log Activity lifecycle and add task menu"

# Задание 4
git add app/src/main/java/com/example/todolist/task04
git commit -m "Task 4: preserve counter state with ViewModel"

# Задание 5
git add app/src/main/java/com/example/todolist/task05
git commit -m "Task 5: implement Home and Details navigation"

# Задание 6
git add app/src/main/java/com/example/todolist/task06
git commit -m "Task 6: adapt layout to window size classes"

# Задание 7
git add app/src/main/java/com/example/todolist/data app/src/main/java/com/example/todolist/domain app/src/main/java/com/example/todolist/presentation app/src/main/java/com/example/todolist/navigation app/src/main/java/com/example/todolist/di app/src/main/assets
git commit -m "Task 7: implement TodoList with Clean Architecture"

# Задание 8
git add app/src/test app/src/androidTest
git commit -m "Task 8: add unit and Compose UI tests"

# Отправка всей истории на GitHub после коммитов
git push -u origin main
git status
git log --oneline
```

Это разделение уже готового проекта на тематические коммиты. В промежуточных коммитах общий `MainActivity` ссылается на файлы последующих заданий; **полная рабочая сборка получается после всех коммитов**. Локальная папка уже содержит все исходники, поэтому приложение можно запускать до создания этих коммитов.
