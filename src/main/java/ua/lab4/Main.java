package ua.lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Консольне меню для створення та перегляду працівників. */
public class Main {
    /** Виконує команди до вибору виходу або завершення потоку введення. */
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("1. Додати працівника");
                System.out.println("2. Показати всіх працівників");
                System.out.println("3. Завершити роботу");
                switch (readText(input, "Ваш вибір: ")) {
                    case "1" -> {
                        employees.add(readEmployee(input));
                        System.out.println("Працівника додано.");
                    }
                    case "2" -> showEmployees(employees);
                    case "3" -> { return; }
                    default -> System.out.println("Виберіть 1, 2 або 3.");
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
        String department = readText(input, "Відділ: ");
        while (true) {
            String value = readText(input, "Зарплата (грн): ").replace(',', '.');
            if (!value.matches("-?[0-9]+([.][0-9]+)?")) {
                System.out.println("Введіть число, наприклад 25000,50.");
                continue;
            }
            try {
                return new Employee(name, position, new BigDecimal(value), department);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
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
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}
