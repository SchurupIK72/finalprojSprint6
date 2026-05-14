# Scooter UI Tests

Maven-проект для автотестов сервиса "Яндекс.Самокат".

## Стек

- Java 11
- Maven
- JUnit 5
- Selenium

## Структура

- `src/main/java` - Page Object, утилиты и базовые классы
- `src/test/java` - тесты

## Запуск

Запуск по умолчанию в Chrome:

```bash
mvn test
```

Запуск в Firefox:

```bash
mvn test -Dbrowser=firefox
```

## Что осталось сделать

- заполнить реальные локаторы в Page Object
- дописать тестовые сценарии
- при необходимости добавить ожидания и тестовые данные

