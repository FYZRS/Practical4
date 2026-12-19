# Практична робота №9 · Варіант 4

Програма зчитує працівників у спільний ArrayList<Employee> до показу меню. Після команди 3 або завершення введення вона записує всі створені записи у вибраний файл. За відсутності файлу список спочатку порожній.

## Збирання та запуск

Виконайте в корені проєкту з JDK 17 або новішим та Maven 3.9.

```sh
mvn clean package
java -jar target/employees.jar
```

Перший запуск використовує input.txt. Для роботи з input.json виконайте окрему команду.

```sh
java -jar target/employees.jar --json
```

Файли незалежні. Програма знаходить їх у поточному робочому каталозі. В обох прикладах є по одному запису кожного типу.

## Формат даних

- [input.txt](input.txt) містить один об’єкт JSON у кожному непорожньому рядку (JSON Lines, UTF-8).
- [input.json](input.json) містить один масив об’єктів JSON у UTF-8.
- Обов’язкові поля кожного запису — type, fullName, position, department, mode та salary. Режими роботи — OFFICE, REMOTE, HYBRID. Зарплата записується числом із крапкою.

| type | Додаткові поля |
| --- | --- |
| Employee | Немає |
| ContractEmployee | contractMonths |
| FullTimeEmployee | vacationDays |
| ProjectEmployee | contractMonths, projectName |
| TeamLead | vacationDays, directReports |

## Перевірка

Виберіть 2 для перегляду, 1 для додавання працівника, 3 для збереження й виходу. Запустіть програму в тому самому режимі та перевірте список командою 2. У підменю створення пункт 0 повертає до головного меню без додавання запису.

## Обробка помилок

Програма повідомляє номер пропущеного запису й зберігає первинні дані у файлі з розширенням .bak. Якщо неможливо прочитати файл або розібрати весь масив JSON, програма завершується без перезапису. Для запису використовується тимчасовий файл. Резервні копії можуть містити персональні дані, тому не публікуйте їх.

Тести [EmployeeFileTest](src/test/java/ua/lab4/EmployeeFileTest.java) працюють у тимчасових каталогах. Повідомлення про пропущені записи під час тестування очікувані.

[Робота №4](https://github.com/FYZRS/Practical4/tree/69435d3) · [№5](https://github.com/FYZRS/Practical4/tree/4304e15) · [№6](https://github.com/FYZRS/Practical4/tree/efd7ebd) · [№7](https://github.com/FYZRS/Practical4/tree/999e0d0) · [№8](https://github.com/FYZRS/Practical4/tree/b3bd587770f811d0cce8eda6d071f380670ba6c9)
