package ua.lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Меню для роботи з єдиним списком працівників різних типів. */
public class Main {
    private final ArrayList<Employee> employees = new ArrayList<>();

    /** Запускає програму й обробляє завершення потоку введення. */
    public static void main(String[] args) {
        System.out.println("Практична робота №7. Варіант 4. Станіслав Тарасенко");
        try (Scanner input = new Scanner(System.in)) {
            new Main().run(input);
        } catch (NoSuchElementException e) {
            System.out.println("Введення завершено.");
        }
    }

    /** Обробляє вибір користувача до команди виходу. */
    private void run(Scanner input) {
        while (true) {
            System.out.println("1. Додати працівника");
            System.out.println("2. Додати працівника за контрактом");
            System.out.println("3. Додати штатного працівника");
            System.out.println("4. Показати всіх працівників");
            System.out.println("5. Завершити роботу");
            int choice = readNumber(input, "Ваш вибір: ", 1, 5);
            if (choice == 5) return;
            if (choice == 4) {
                showEmployees();
            } else {
                employees.add(readEmployee(input, choice));
                System.out.println("Працівника додано.");
            }
        }
    }

    /** Зчитує спільні поля, потім запитує дані вибраного типу. */
    private Employee readEmployee(Scanner input, int choice) {
        String name = readText(input, "Ім’я та прізвище: ");
        String position = readText(input, "Посада: ");
        String department = readText(input, "Відділ: ");
        WorkMode[] modes = WorkMode.values();
        for (int i = 0; i < modes.length; i++) {
            System.out.println((i + 1) + ". " + modes[i]);
        }
        int number = readNumber(input, "Формат роботи: ", 1, modes.length);
        WorkMode mode = modes[number - 1];
        BigDecimal salary = readSalary(input);
        return switch (choice) {
            case 1 -> new Employee(name, position, salary, department, mode);
            case 2 -> new ContractEmployee(name, position, salary, department, mode,
                    readNumber(input, "Строк контракту (міс.): ", 1, Integer.MAX_VALUE));
            case 3 -> new FullTimeEmployee(name, position, salary, department, mode,
                    readNumber(input, "Відпустка (днів на рік): ", 0, 365));
            default -> throw new IllegalArgumentException("Невідомий тип працівника.");
        };
    }

    /** Повторює запит, доки рядок не міститиме текст. */
    private String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().strip();
            if (!value.isEmpty()) return value;
            System.out.println("Поле не може бути порожнім.");
        }
    }

    /** Перевіряє ціле число в заданих межах включно. */
    private int readNumber(Scanner input, String prompt, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(readText(input, prompt));
                if (value >= min && value <= max) return value;
                if (max == Integer.MAX_VALUE) {
                    System.out.println("Введіть додатне ціле число.");
                } else {
                    System.out.println("Введіть число від " + min + " до " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число.");
            }
        }
    }

    /** Приймає невід’ємну суму в гривнях із точністю до копійки. */
    private BigDecimal readSalary(Scanner input) {
        while (true) {
            String value = readText(input, "Зарплата (грн): ").replace(',', '.');
            if (value.matches("[0-9]+([.][0-9]{1,2})?")) return new BigDecimal(value);
            System.out.println("Введіть невід’ємну суму, наприклад 25000,50.");
        }
    }

    /** Викликає перевизначений метод фактичного класу кожного об’єкта. */
    private void showEmployees() {
        if (employees.isEmpty()) System.out.println("Список порожній.");
        int number = 1;
        for (Employee employee : employees) {
            System.out.println(number++ + ". " + employee.toString());
        }
    }
}
