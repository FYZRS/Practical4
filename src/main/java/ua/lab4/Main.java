package ua.lab4;

import java.io.IOException;
import java.nio.file.Path;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Меню для роботи з єдиним списком працівників різних типів. */
public class Main {
    private final ArrayList<Employee> employees;

    /** Використовує список, відновлений з вибраного файлу. */
    private Main(ArrayList<Employee> employees) {
        this.employees = employees;
    }

    /** Завантажує дані перед меню та зберігає їх після виходу або кінця введення. */
    public static void main(String[] args) {
        System.out.println("Практична робота №9. Варіант 4. Станіслав Тарасенко");
        if (args.length > 1 || (args.length == 1 && !args[0].equals("--json"))) {
            System.err.println("Запуск: java -jar target/employees.jar [--json]");
            return;
        }
        Path path = Path.of(args.length == 0 ? "input.txt" : "input.json");
        EmployeeFile file = new EmployeeFile(path);
        ArrayList<Employee> list;
        try {
            list = file.load();
        } catch (IOException e) {
            System.err.println("Помилка читання " + path + ": " + e.getMessage());
            return;
        }
        System.out.println("Завантажено з " + path + ": " + list.size());
        try (Scanner input = new Scanner(System.in)) {
            new Main(list).run(input);
        } catch (NoSuchElementException e) {
            System.out.println("Введення завершено.");
        }
        try {
            file.save(list);
            System.out.println("Збережено у " + path + ": " + list.size());
        } catch (IOException e) {
            System.err.println("Помилка запису " + path + ": " + e.getMessage());
        }
    }

    /** Обробляє вибір користувача до команди виходу. */
    private void run(Scanner input) {
        while (true) {
            System.out.println("1. Створити новий об’єкт");
            System.out.println("2. Вивести інформацію про всі об’єкти");
            System.out.println("3. Завершити роботу");
            int choice = readNumber(input, "Ваш вибір: ", 1, 3);
            if (choice == 3) return;
            if (choice == 2) showEmployees();
            else createEmployee(input);
        }
    }

    /** Дає змогу повернутися до головного меню без створення запису. */
    private void createEmployee(Scanner input) {
        System.out.println("1. Працівник");
        System.out.println("2. Працівник за контрактом");
        System.out.println("3. Штатний працівник");
        System.out.println("4. Працівник проєкту");
        System.out.println("5. Керівник команди");
        System.out.println("0. Повернутися до головного меню");
        int type = readNumber(input, "Тип об’єкта: ", 0, 5);
        if (type == 0) return;
        employees.add(readEmployee(input, type));
        System.out.println("Працівника додано.");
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
            case 4 -> new ProjectEmployee(name, position, salary, department, mode,
                    readNumber(input, "Строк контракту (міс.): ", 1, Integer.MAX_VALUE),
                    readText(input, "Назва проєкту: "));
            case 5 -> new TeamLead(name, position, salary, department, mode,
                    readNumber(input, "Відпустка (днів на рік): ", 0, 365),
                    readNumber(input, "Кількість підлеглих: ", 1, Integer.MAX_VALUE));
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
