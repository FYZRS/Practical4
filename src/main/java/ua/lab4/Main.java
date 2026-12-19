package ua.lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Консольне меню для створення та перегляду працівників. */
public class Main {
    /** Виконує команди до вибору виходу або завершення потоку введення. */
    public static void main(String[] args) {
        System.out.println("Практична робота №6. Варіант 4. Станіслав Тарасенко");
        System.out.println("Облік працівників");
        ArrayList<Employee> employees = new ArrayList<>();
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("1. Додати працівника");
                System.out.println("2. Показати всіх працівників");
                System.out.println("3. Скопіювати працівника");
                System.out.println("4. Показати лічильник");
                System.out.println("5. Завершити роботу");
                switch (readText(input, "Ваш вибір: ")) {
                    case "1" -> {
                        employees.add(readEmployee(input));
                        System.out.println("Працівника додано.");
                    }
                    case "2" -> showEmployees(employees);
                    case "3" -> copyEmployee(input, employees);
                    case "4" -> System.out.println("Створено об’єктів: "
                            + Employee.getCreatedCount());
                    case "5" -> { return; }
                    default -> System.out.println("Виберіть пункт від 1 до 5.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Введення завершено.");
        }
    }

    /** Зчитує дані працівника й повторює запит суми після помилки. */
    private static Employee readEmployee(Scanner input) {
        String name = readText(input, "Ім’я та прізвище: ");
        String position = readText(input, "Посада: ");
        Department department = new Department(readText(input, "Відділ: "));
        WorkMode[] modes = WorkMode.values();
        for (int i = 0; i < modes.length; i++) {
            System.out.println((i + 1) + ". " + modes[i]);
        }
        WorkMode mode = modes[readIndex(input, "Формат роботи: ", modes.length)];
        while (true) {
            String value = readText(input, "Зарплата (грн): ").replace(',', '.');
            if (!value.matches("-?[0-9]+([.][0-9]+)?")) {
                System.out.println("Введіть число, наприклад 25000,50.");
                continue;
            }
            try {
                return new Employee(name, position, new BigDecimal(value), department, mode);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /** Перетворює номер від 1 до size на індекс масиву або списку. */
    private static int readIndex(Scanner input, String prompt, int size) {
        if (size <= 0) throw new IllegalArgumentException("Немає варіантів вибору.");
        while (true) {
            try {
                int number = Integer.parseInt(readText(input, prompt));
                if (number >= 1 && number <= size) return number - 1;
                System.out.println("Введіть номер від 1 до " + size + ".");
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число.");
            }
        }
    }

    /** Додає копію вибраного запису та показує зміну лічильника. */
    private static void copyEmployee(Scanner input, ArrayList<Employee> employees) {
        showEmployees(employees);
        if (employees.isEmpty()) return;
        int index = readIndex(input, "Номер працівника: ", employees.size());
        Employee source = employees.get(index);
        int before = Employee.getCreatedCount();
        Employee copy = new Employee(source);
        employees.add(copy);
        System.out.println("Створено об’єктів: " + before + " → " + Employee.getCreatedCount());
        System.out.println("Спільний відділ: "
                + (source.getDepartmentObject() == copy.getDepartmentObject()));
    }

    /** Запитує непорожній рядок і прибирає крайні пробіли. */
    private static String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().strip();
            if (!value.isEmpty()) return value;
            System.out.println("Поле не може бути порожнім.");
        }
    }

    /** Виводить список у порядку додавання або повідомляє, що він порожній. */
    private static void showEmployees(ArrayList<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("Список порожній.");
        }
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i));
        }
    }
}
