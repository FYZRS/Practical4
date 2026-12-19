package ua.lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Employee {
    private String fullName;
    private String position;
    private BigDecimal salary;

    public Employee(String fullName, String position, BigDecimal salary) {
        setFullName(fullName);
        setPosition(position);
        setSalary(salary);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Вкажіть ім’я та прізвище.");
        }
        this.fullName = fullName.strip();
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        if (position == null || position.isBlank()) {
            throw new IllegalArgumentException("Вкажіть посаду.");
        }
        this.position = position.strip();
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        if (salary == null || salary.signum() < 0) {
            throw new IllegalArgumentException("Зарплата має бути невід’ємною.");
        }
        this.salary = salary.setScale(2, RoundingMode.UNNECESSARY);
    }

    @Override
    public String toString() {
        return fullName + " — " + position + ", зарплата " + salary.toPlainString() + " грн";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee other)) return false;
        return fullName.equals(other.fullName)
                && position.equals(other.position)
                && salary.equals(other.salary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, position, salary);
    }
}
