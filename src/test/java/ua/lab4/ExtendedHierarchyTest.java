package ua.lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Перевіряє нові типи та спільну колекцію працівників. */
class ExtendedHierarchyTest {
    private final BigDecimal pay = new BigDecimal("10000.25");

    /** Створює працівника проєкту за контрактом на шість місяців. */
    private ProjectEmployee project(String name) {
        return new ProjectEmployee("Іван", "Інженер", pay, "ІТ", WorkMode.REMOTE, 6, name);
    }

    /** Створює керівника з указаною кількістю підлеглих. */
    private TeamLead lead(int reports) {
        return new TeamLead("Анна", "Керівник", pay, "ІТ", WorkMode.HYBRID, 24, reports);
    }

    /** Загальна сума залежить від актуальної зарплати та строку. */
    @Test
    void calculatesTotalWithoutRoundingErrors() {
        ProjectEmployee employee = project(" Орбіта ");
        assertEquals("Орбіта", employee.getProjectName());
        assertEquals(new BigDecimal("60001.50"), employee.getContractTotal());
        employee.setSalary(BigDecimal.TEN);
        assertEquals(new BigDecimal("60.00"), employee.getContractTotal());
    }

    /** Порожню назву проєкту та відсутність підлеглих відхилено. */
    @Test
    void rejectsInvalidExtraFields() {
        assertThrows(IllegalArgumentException.class, () -> project("  "));
        assertThrows(IllegalArgumentException.class, () -> project(null));
        assertThrows(IllegalArgumentException.class, () -> lead(0));
        assertThrows(IllegalArgumentException.class, () -> lead(-1));
    }

    /** Обидва нові класи успадковують обмеження батьківських класів. */
    @Test
    void validatesInheritedFields() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectEmployee(
                "Іван", "Інженер", pay, "ІТ", WorkMode.REMOTE, 0, "Орбіта"));
        assertThrows(IllegalArgumentException.class, () -> new TeamLead(
                "Анна", "Керівник", pay, "ІТ", WorkMode.HYBRID, 366, 2));
    }

    /** Розмір команди включає керівника та не переповнює int. */
    @Test
    void countsLeaderOnce() {
        assertEquals(2L, lead(1).getTeamSize());
        assertEquals(2147483648L, lead(Integer.MAX_VALUE).getTeamSize());
    }

    /** Порівняння враховує нові поля. */
    @Test
    void comparesAdditionalFields() {
        assertEquals(project("А"), project("А"));
        assertNotEquals(project("А"), project("Б"));
        assertNotEquals(lead(2), lead(3));
        assertEquals(lead(3).hashCode(), lead(3).hashCode());
    }

    /** Метод toString вибирається за фактичним типом у спільному списку. */
    @Test
    void printsAllFiveTypes() {
        ArrayList<Employee> list = new ArrayList<>();
        list.add(new Employee("Олег", "Юрист", pay));
        list.add(new ContractEmployee("Іра", "Автор", pay, "Медіа", WorkMode.OFFICE, 3));
        list.add(new FullTimeEmployee("Єва", "Редактор", pay, "Медіа", WorkMode.OFFICE, 20));
        list.add(project("Орбіта"));
        list.add(lead(4));
        assertEquals(5, list.size());
        assertTrue(list.get(0).toString().contains("Олег"));
        assertTrue(list.get(1).toString().contains("контракт: 3 міс."));
        assertTrue(list.get(2).toString().contains("відпустка: 20 дн."));
        assertTrue(list.get(3).toString().contains("проєкт: Орбіта, за контрактом: 60001.50"));
        assertTrue(list.get(4).toString().contains("підлеглих: 4, разом із керівником: 5"));
    }
}
