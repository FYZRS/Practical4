package ua.lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Дані працівника та його місячна зарплата у гривнях. */
public final class Employee {
    private static int createdCount;
    private String fullName;
    private String position;
    private BigDecimal salary;
    private Department department;
    private WorkMode workMode;

    /** Створює працівника без призначеного відділу. */
    public Employee(String fullName, String position, BigDecimal salary) {
        this(fullName, position, salary, "Без відділу");
    }

    /** Створює працівника та перевіряє параметри через сетери. */
    public Employee(String fullName, String position, BigDecimal salary, String department) {
        this(fullName, position, salary, new Department(department), WorkMode.OFFICE);
    }

    /** Приймає незалежний об’єкт відділу та формат роботи. */
    public Employee(String fullName, String position, BigDecimal salary,
                    Department department, WorkMode workMode) {
        assignDepartment(department);
        setWorkMode(workMode);
        setFullName(fullName);
        setPosition(position);
        setSalary(salary);
        createdCount++;
    }

    /** Копіює дані працівника, зберігаючи посилання на спільний відділ. */
    public Employee(Employee source) {
        this(requireSource(source).fullName, source.position, source.salary,
                source.department, source.workMode);
    }

    /** Відхиляє відсутній оригінал до читання його полів. */
    private static Employee requireSource(Employee source) {
        if (source == null) {
            throw new IllegalArgumentException("Виберіть працівника для копіювання.");
        }
        return source;
    }

    /** Повертає кількість успішно створених працівників, включно з копіями. */
    public static int getCreatedCount() {
        return createdCount;
    }

    /** Відхиляє відсутній або порожній текст до зміни поля. */
    private static String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.strip();
    }

    /** Повертає назву відділу. */
    public String getDepartment() {
        return department.getName();
    }

    /** Задає назву відділу без зайвих пробілів. */
    public void setDepartment(String department) {
        assignDepartment(new Department(department));
    }

    /** Повертає спільний об’єкт відділу. */
    public Department getDepartmentObject() {
        return department;
    }

    /** Призначає наявний відділ без створення його копії. */
    public void assignDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Вкажіть відділ.");
        }
        this.department = department;
    }

    /** Повертає формат роботи. */
    public WorkMode getWorkMode() {
        return workMode;
    }

    /** Перевіряє наявність формату роботи. */
    public void setWorkMode(WorkMode workMode) {
        if (workMode == null) {
            throw new IllegalArgumentException("Вкажіть формат роботи.");
        }
        this.workMode = workMode;
    }

    /** Повертає ім’я та прізвище. */
    public String getFullName() {
        return fullName;
    }

    /** Перевіряє та зберігає ім’я і прізвище. */
    public void setFullName(String fullName) {
        this.fullName = requireText(fullName, "Вкажіть ім’я та прізвище.");
    }

    /** Повертає посаду. */
    public String getPosition() {
        return position;
    }

    /** Перевіряє та зберігає посаду. */
    public void setPosition(String position) {
        this.position = requireText(position, "Вкажіть посаду.");
    }

    /** Повертає зарплату в гривнях із копійками. */
    public BigDecimal getSalary() {
        return salary;
    }

    /** Зберігає невід’ємну зарплату з точністю до копійки. */
    public void setSalary(BigDecimal salary) {
        if (salary == null || salary.signum() < 0) {
            throw new IllegalArgumentException("Зарплата має бути невід’ємною.");
        }
        try {
            this.salary = salary.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Вкажіть суму з точністю до копійки.", e);
        }
    }

    /** Формує рядок списку працівників. */
    @Override
    public String toString() {
        return fullName + " — " + position + ", " + department
                + ", " + workMode + ", зарплата " + salary.toPlainString() + " грн";
    }

    /** Порівнює працівників за всіма полями. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee other)) return false;
        return fullName.equals(other.fullName)
                && position.equals(other.position)
                && department.equals(other.department)
                && workMode == other.workMode
                && salary.equals(other.salary);
    }

    /** Обчислює хеш за полями, які використовує equals. */
    @Override
    public int hashCode() {
        return Objects.hash(fullName, position, salary, department, workMode);
    }
}
