package ua.lab4;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Перевіряє правила створення та оновлення працівника. */
class EmployeeTest {
    private final Employee employee = new Employee(
            "Олена Коваль", "Бухгалтер", new BigDecimal("25000.50"), "Фінанси");

    /** Конструктор відхиляє від’ємну зарплату. */
    @Test
    void constructorRejectsNegativeSalary() {
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Олена", "Бухгалтер", BigDecimal.valueOf(-1), "Фінанси"));
    }

    /** Конструктор вимагає непорожній відділ. */
    @Test
    void constructorRejectsBlankDepartment() {
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Олена", "Бухгалтер", BigDecimal.ZERO, "   "));
    }

    /** Помилкові текстові значення не змінюють стан об’єкта. */
    @Test
    void settersRejectMissingText() {
        assertThrows(IllegalArgumentException.class, () -> employee.setFullName(null));
        assertThrows(IllegalArgumentException.class, () -> employee.setPosition("  "));
        assertThrows(IllegalArgumentException.class, () -> employee.setDepartment(""));
        assertEquals("Олена Коваль", employee.getFullName());
        assertEquals("Бухгалтер", employee.getPosition());
        assertEquals("Фінанси", employee.getDepartment());
    }

    /** Сетер відхиляє відсутню суму, від’ємну суму й частки копійки. */
    @Test
    void salarySetterPreservesPreviousValue() {
        assertThrows(IllegalArgumentException.class, () -> employee.setSalary(null));
        assertThrows(IllegalArgumentException.class, () ->
                employee.setSalary(new BigDecimal("-0.01")));
        assertThrows(IllegalArgumentException.class, () ->
                employee.setSalary(new BigDecimal("1.001")));
        assertEquals(new BigDecimal("25000.50"), employee.getSalary());
    }

    /** Нульова зарплата допустима, а крайні пробіли вилучаються. */
    @Test
    void acceptsZeroAndTrimsDepartment() {
        employee.setSalary(BigDecimal.ZERO);
        employee.setDepartment("  Облік  ");
        assertEquals(new BigDecimal("0.00"), employee.getSalary());
        assertEquals("Облік", employee.getDepartment());
    }

    /** Відділ впливає на рівність та відображення працівників. */
    @Test
    void departmentParticipatesInEqualityAndOutput() {
        Employee copy = new Employee("Олена Коваль", "Бухгалтер",
                new BigDecimal("25000.5"), "Фінанси");
        assertEquals(employee, copy);
        assertEquals(employee.hashCode(), copy.hashCode());
        copy.setDepartment("Облік");
        assertNotEquals(employee, copy);
        assertTrue(copy.toString().contains("Облік"));
    }
}
