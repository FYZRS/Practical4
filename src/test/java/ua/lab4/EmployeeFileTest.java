package ua.lab4;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

/** Перевіряє обидва формати в окремому тимчасовому каталозі. */
class EmployeeFileTest {
    @TempDir Path dir;

    /** Перевіряє всі типи, точність сум, порядок і повторний запис без дублікатів. */
    @ParameterizedTest
    @ValueSource(strings = {"input.txt", "input.json"})
    void roundTripAllTypes(String name) throws IOException {
        EmployeeFile file = new EmployeeFile(dir.resolve(name));
        ArrayList<Employee> list = file.load();
        assertTrue(list.isEmpty());
        BigDecimal pay = new BigDecimal("1234.56");
        WorkMode mode = WorkMode.REMOTE;
        list.add(new Employee("Юлія", "Автор", pay, "Медіа", mode));
        list.add(new ContractEmployee("Іван", "Інженер", pay, "ІТ", mode, 6));
        list.add(new FullTimeEmployee("Олег", "Юрист", pay, "Право", mode, 24));
        list.add(new ProjectEmployee("Марія", "Дизайнер", pay, "ІТ", mode, 3, "Київ | Схід"));
        list.add(new TeamLead("Анна", "Керівник", pay, "ІТ", WorkMode.HYBRID, 28, 4));
        file.save(list);
        assertEquals(list, file.load());
        file.save(file.load());
        assertEquals(list, file.load());
    }

    /** Порожню колекцію можна відновити в кожному форматі. */
    @ParameterizedTest
    @ValueSource(strings = {"input.txt", "input.json"})
    void emptyList(String name) throws IOException {
        Path path = dir.resolve(name);
        EmployeeFile file = new EmployeeFile(path);
        file.save(new ArrayList<>());
        assertTrue(Files.exists(path));
        assertTrue(file.load().isEmpty());
    }

    /** Помилкові рядки не заважають читанню коректних записів. */
    @Test
    void skipsBadRowsAndBacksUpOriginal() throws IOException {
        Path path = dir.resolve("input.txt");
        EmployeeFile file = new EmployeeFile(path);
        Employee employee = new Employee("Іван", "Автор", BigDecimal.ONE);
        String row = new EmployeeCodec().encode(employee).toString();
        String data = String.join(System.lineSeparator(), "bad", row,
                row.replace("Employee", "Unknown"), row.replace("1.00", "-1.00"));
        Files.writeString(path, data);
        ArrayList<Employee> list = file.load();
        assertEquals(1, list.size());
        assertEquals(employee, list.get(0));
        file.save(list);
        String[] backups = dir.toFile().list((folder, name) -> name.endsWith(".bak"));
        assertNotNull(backups);
        assertEquals(1, backups.length);
        assertEquals(data, Files.readString(dir.resolve(backups[0])));
    }

    /** Некоректний елемент масиву пропускається окремо. */
    @Test
    void skipsInvalidJsonElement() throws IOException {
        Path path = dir.resolve("input.json");
        Employee employee = new Employee("Іван", "Автор", BigDecimal.ONE);
        Files.writeString(path, "[null," + new EmployeeCodec().encode(employee) + "]");
        assertEquals(java.util.List.of(employee), new EmployeeFile(path).load());
    }

    /** Пошкоджений документ не перезаписується порожнім списком. */
    @Test
    void refusesBrokenJson() throws IOException {
        Path path = dir.resolve("input.json");
        Files.writeString(path, "[{");
        assertThrows(IOException.class, () -> new EmployeeFile(path).load());
        assertEquals("[{", Files.readString(path));
    }
}
