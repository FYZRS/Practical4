package ua.lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Перевіряє ієрархію працівників та поліморфне виведення. */
class EmployeeHierarchyTest {
    private final BigDecimal pay = new BigDecimal("25000.50");

    /** Створює працівника з указаним строком контракту. */
    private ContractEmployee contract(int months) {
        return new ContractEmployee("Іван", "Фахівець", pay, "ІТ", WorkMode.OFFICE, months);
    }

    /** Створює штатного працівника із заданою відпусткою. */
    private FullTimeEmployee staff(int days) {
        return new FullTimeEmployee("Іван", "Фахівець", pay, "ІТ", WorkMode.OFFICE, days);
    }

    /** Перевіряє результат виклику через посилання базового типу. */
    @Test
    void mixedListUsesOverriddenMethods() {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Іван", "Фахівець", pay, "ІТ"));
        employees.add(contract(12));
        employees.add(staff(24));
        String base = "Іван — Фахівець, ІТ, офіс, зарплата 25000.50 грн";
        assertEquals(base, employees.get(0).toString());
        assertEquals(base + ", контракт: 12 міс.", employees.get(1).toString());
        assertEquals(base + ", відпустка: 24 дн.", employees.get(2).toString());
    }

    /** Строк контракту має становити щонайменше місяць. */
    @Test
    void contractRequiresPositiveMonths() {
        assertThrows(IllegalArgumentException.class, () -> contract(0));
        assertThrows(IllegalArgumentException.class, () -> contract(-1));
        assertEquals(1, contract(1).getContractMonths());
    }

    /** Перевіряє обидві межі кількості днів відпустки. */
    @Test
    void vacationRangeIncludesEndpoints() {
        assertThrows(IllegalArgumentException.class, () -> staff(-1));
        assertThrows(IllegalArgumentException.class, () -> staff(366));
        assertEquals(0, staff(0).getVacationDays());
        assertEquals(365, staff(365).getVacationDays());
    }

    /** Конструктори нащадків застосовують перевірки базового класу. */
    @Test
    void subclassesValidateCommonFields() {
        assertThrows(IllegalArgumentException.class, () ->
                new ContractEmployee(" ", "Фахівець", pay, "ІТ", WorkMode.OFFICE, 1));
        assertThrows(IllegalArgumentException.class, () ->
                new FullTimeEmployee("Іван", "Фахівець", pay, "ІТ", null, 24));
    }

    /** Рівність залежить від типу та додаткових полів. */
    @Test
    void equalityIncludesRuntimeTypeAndSpecificFields() {
        Employee base = new Employee("Іван", "Фахівець", pay, "ІТ");
        assertNotEquals(base, contract(12));
        assertNotEquals(contract(12), base);
        assertNotEquals(contract(12), staff(12));
        assertNotEquals(contract(1), contract(2));
        assertNotEquals(staff(20), staff(21));
        assertEquals(contract(12), contract(12));
        assertEquals(staff(24).hashCode(), staff(24).hashCode());
    }
}
