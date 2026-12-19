package ua.lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int count = readCount(input);
            ArrayList<Employee> employees = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                System.out.println("Працівник №" + (i + 1));
                String name = readText(input, "Ім’я та прізвище: ");
                String position = readText(input, "Посада: ");
                BigDecimal salary = readSalary(input);
                employees.add(new Employee(name, position, salary));
            }

            System.out.println("\nСписок працівників");
            for (Employee employee : employees) {
                System.out.println(employee.toString());
            }
        } catch (NoSuchElementException e) {
            System.out.println("Введення завершено до заповнення списку.");
        }
    }

    private static String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().strip();
            if (!value.isEmpty()) return value;
            System.out.println("Поле не може бути порожнім.");
        }
    }

    private static int readCount(Scanner input) {
        while (true) {
            String value = readText(input, "Кількість працівників: ");
            try {
                int count = Integer.parseInt(value);
                if (count > 0) return count;
            } catch (NumberFormatException e) {
                // Повторюємо запит і для тексту, і для чисел поза межами int.
            }
            System.out.println("Введіть ціле число більше нуля.");
        }
    }

    private static BigDecimal readSalary(Scanner input) {
        while (true) {
            String value = readText(input, "Зарплата (грн): ").replace(',', '.');
            if (value.matches("[0-9]+([.][0-9]{1,2})?")) {
                return new BigDecimal(value);
            }
            System.out.println("Введіть невід’ємну суму, наприклад 25000,50.");
        }
    }
}
