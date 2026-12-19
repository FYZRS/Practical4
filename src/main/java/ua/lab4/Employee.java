package ua.lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Дані працівника та його місячна зарплата у гривнях. */
public final class Employee {
    private String fullName;
    private String position;
    private BigDecimal salary;
    private String department;

    /** Створює працівника без призначеного відділу. */
    public Employee(String fullName, String position, BigDecimal salary) {
        this(fullName, position, salary, "Без відділу");
    }

    /** Створює працівника та перевіряє параметри через сетери. */
    public Employee(String fullName, String position, BigDecimal salary, String department) {
        setDepartment(department);
        setFullName(fullName);
        setPosition(position);
        setSalary(salary);
    }

    /** Повертає назву відділу. */
    public String getDepartment() {
        return department;
    }

    /** Задає назву відділу без зайвих пробілів. */
    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Вкажіть відділ.");
        }
        this.department = department.strip();
    }

    /** Повертає ім’я та прізвище. */
    public String getFullName() {
        return fullName;
    }

    /** Перевіряє та зберігає ім’я і прізвище. */
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Вкажіть ім’я та прізвище.");
        }
        this.fullName = fullName.strip();
    }

    /** Повертає посаду. */
    public String getPosition() {
        return position;
    }

    /** Перевіряє та зберігає посаду. */
    public void setPosition(String position) {
        if (position == null || position.isBlank()) {
            throw new IllegalArgumentException("Вкажіть посаду.");
        }
        this.position = position.strip();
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
        this.salary = salary.setScale(2, RoundingMode.UNNECESSARY);
    }

    /** Формує рядок списку працівників. */
    @Override
    public String toString() {
        return fullName + " — " + position + ", " + department
                + ", зарплата " + salary.toPlainString() + " грн";
    }

    /** Порівнює працівників за всіма чотирма полями. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee other)) return false;
        return fullName.equals(other.fullName)
                && position.equals(other.position)
                && department.equals(other.department)
                && salary.equals(other.salary);
    }

    /** Обчислює хеш за полями, які використовує equals. */
    @Override
    public int hashCode() {
        return Objects.hash(fullName, position, salary, department);
    }
}
