package ua.lab4;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Перевіряє копіювання, агрегацію, формат роботи та лічильник. */
class EmployeeCopyTest {
    private final Department team = new Department("Фінанси");

    /** Створює працівника зі спільним відділом. */
    private Employee sample() {
        return new Employee("Олена", "Бухгалтер", BigDecimal.TEN, team, WorkMode.HYBRID);
    }

    /** Копія має власні поля, але посилається на той самий відділ. */
    @Test
    void copySharesDepartmentButKeepsIndependentState() {
        Employee original = sample();
        Employee copy = new Employee(original);
        assertNotSame(original, copy);
        assertEquals(original, copy);
        assertSame(team, copy.getDepartmentObject());
        assertEquals(WorkMode.HYBRID, copy.getWorkMode());
        copy.assignDepartment(new Department("Облік"));
        copy.setSalary(BigDecimal.ZERO);
        assertSame(team, original.getDepartmentObject());
        assertEquals(new BigDecimal("10.00"), original.getSalary());
    }

    /** Кожен конструктор збільшує лічильник рівно на одиницю. */
    @Test
    void countsEachSuccessfulConstructionOnce() {
        int before = Employee.getCreatedCount();
        Employee employee = sample();
        new Employee(employee);
        new Employee("Іван", "Менеджер", BigDecimal.ZERO);
        new Employee("Іван", "Менеджер", BigDecimal.ZERO, "Продажі");
        assertEquals(before + 4, Employee.getCreatedCount());
    }

    /** Невдалі спроби створення не збільшують лічильник. */
    @Test
    void ignoresFailedConstruction() {
        int before = Employee.getCreatedCount();
        assertThrows(IllegalArgumentException.class, () -> new Employee(null));
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Іван", "Менеджер", BigDecimal.ONE, team, null));
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Іван", "Менеджер", BigDecimal.valueOf(-1)));
        assertEquals(before, Employee.getCreatedCount());
    }

    /** Відділ і формат роботи мають бути визначені. */
    @Test
    void rejectsMissingValuesWithoutMutation() {
        Employee employee = sample();
        assertThrows(IllegalArgumentException.class, () -> new Department("  "));
        assertThrows(IllegalArgumentException.class, () -> employee.assignDepartment(null));
        assertThrows(IllegalArgumentException.class, () -> employee.setWorkMode(null));
        assertSame(team, employee.getDepartmentObject());
        assertEquals(WorkMode.HYBRID, employee.getWorkMode());
    }

    /** Формат впливає на рівність та виведення даних. */
    @Test
    void modeAffectsEqualityAndOutput() {
        Employee employee = sample();
        Employee copy = new Employee(employee);
        copy.setWorkMode(WorkMode.REMOTE);
        assertNotEquals(employee, copy);
        assertTrue(copy.toString().contains("дистанційно"));
    }
}
