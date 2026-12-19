package ua.lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Дані працівника та його місячна зарплата у гривнях. */
public class Employee {
    private String fullName;
    private String position;
    private BigDecimal salary;
    private String department;
    private WorkMode workMode;

    /** Створює працівника без призначеного відділу. */
    public Employee(String fullName, String position, BigDecimal salary) {
        this(fullName, position, salary, "Без відділу");
    }

    /** Створює працівника та перевіряє параметри через сетери. */
    public Employee(String fullName, String position, BigDecimal salary, String department) {
        this(fullName, position, salary, department, WorkMode.OFFICE);
    }

    /** Перевіряє всі спільні дані працівника. */
    public Employee(String fullName, String position, BigDecimal salary,
                    String department, WorkMode workMode) {
        setDepartment(department);
        setWorkMode(workMode);
        setFullName(fullName);
        setPosition(position);
        setSalary(salary);
    }

    /** Відхиляє відсутній або порожній текст до зміни поля. */
    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.strip();
    }

    /** Повертає назву відділу. */
    public String getDepartment() {
        return department;
    }

    /** Задає назву відділу без зайвих пробілів. */
    public final void setDepartment(String department) {
        this.department = requireText(department, "Вкажіть відділ.");
    }

    /** Повертає формат роботи. */
    public WorkMode getWorkMode() {
        return workMode;
    }

    /** Перевіряє наявність формату роботи. */
    public final void setWorkMode(WorkMode workMode) {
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
    public final void setFullName(String fullName) {
        this.fullName = requireText(fullName, "Вкажіть ім’я та прізвище.");
    }

    /** Повертає посаду. */
    public String getPosition() {
        return position;
    }

    /** Перевіряє та зберігає посаду. */
    public final void setPosition(String position) {
        this.position = requireText(position, "Вкажіть посаду.");
    }

    /** Повертає зарплату в гривнях із копійками. */
    public BigDecimal getSalary() {
        return salary;
    }

    /** Зберігає невід’ємну зарплату з точністю до копійки. */
    public final void setSalary(BigDecimal salary) {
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
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee other = (Employee) obj;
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
