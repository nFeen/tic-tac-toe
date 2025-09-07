# Tic-Tac-Toe — встроенная БД (H2)

Проект сконфигурирован на встроенную файловую БД H2 — внешняя СУБД не требуется.

## Запуск

Windows:

```bash
./gradlew.bat bootRun
```

Linux/macOS:

```bash
./gradlew bootRun
```

После первого запуска файлы БД появятся в каталоге `./data` рядом с проектом.

## Консоль H2

- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:file:./data/tictactoe`
- User Name: `sa`
- Password: (пусто)

## Профили тестов

Тесты используют in-memory H2 и не трогают файловую БД.

