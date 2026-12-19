package ua.lab4;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/** Зберігає записи UTF-8 по одному в рядку або як масив JSON. */
final class EmployeeFile {
    private final Path file;
    private final boolean json;
    private final EmployeeCodec codec = new EmployeeCodec();
    private final Gson gson = new GsonBuilder().setStrictness(Strictness.STRICT).create();

    /** Визначає формат за розширенням файлу. */
    EmployeeFile(Path file) {
        this.file = file.toAbsolutePath();
        json = file.getFileName().toString().endsWith(".json");
    }

    /** Пропускає помилкові записи та зберігає оригінал у резервній копії. */
    ArrayList<Employee> load() throws IOException {
        ArrayList<Employee> employees = new ArrayList<>();
        if (Files.notExists(file)) return employees;
        String data = Files.readString(file);
        if (data.isBlank()) return employees;
        int errors = 0;
        if (json) {
            JsonElement root;
            try {
                root = gson.fromJson(data, JsonElement.class);
            } catch (JsonParseException e) {
                throw new IOException("Пошкоджено структуру JSON.", e);
            }
            if (root == null || !root.isJsonArray()) {
                throw new IOException("Очікувався масив JSON.");
            }
            int index = 0;
            for (JsonElement row : root.getAsJsonArray()) {
                index++;
                try {
                    employees.add(codec.decode(row));
                } catch (IllegalArgumentException e) {
                    report(index, e);
                    errors++;
                }
            }
        } else {
            String[] lines = data.split("\\r\\n|\\n|\\r");
            for (int i = 0; i < lines.length; i++) {
                if (lines[i].isBlank()) continue;
                try {
                    employees.add(codec.decode(gson.fromJson(lines[i], JsonElement.class)));
                } catch (JsonParseException | IllegalArgumentException e) {
                    report(i + 1, e);
                    errors++;
                }
            }
        }
        if (errors > 0) {
            Path backup = Files.createTempFile(file.getParent(), file.getFileName() + "-", ".bak");
            Files.writeString(backup, data);
            System.err.println("Оригінал збережено: " + backup);
        }
        return employees;
    }

    /** Виводить номер рядка або елемента масиву й причину пропуску. */
    private void report(int index, RuntimeException error) {
        System.err.println("Пропущено запис №" + index + ": " + error.getMessage());
    }

    /** Замінює файл лише після повного запису даних у тимчасовий файл. */
    void save(ArrayList<Employee> employees) throws IOException {
        String content;
        if (json) {
            JsonArray rows = new JsonArray();
            for (Employee employee : employees) rows.add(codec.encode(employee));
            content = gson.toJson(rows) + System.lineSeparator();
        } else {
            StringBuilder rows = new StringBuilder();
            for (Employee employee : employees) {
                rows.append(gson.toJson(codec.encode(employee))).append(System.lineSeparator());
            }
            content = rows.toString();
        }
        Path temp = Files.createTempFile(file.getParent(), "employees-", ".tmp");
        try {
            Files.writeString(temp, content);
            try {
                Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
