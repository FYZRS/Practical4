package ua.lab4;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigDecimal;

/** Перетворює працівника на запис і відновлює його через конструктор. */
final class EmployeeCodec {
    /** Записує спільні поля та атрибути всіх рівнів ієрархії. */
    JsonObject encode(Employee employee) {
        JsonObject row = new JsonObject();
        row.addProperty("type", employee.getClass().getSimpleName());
        row.addProperty("fullName", employee.getFullName());
        row.addProperty("position", employee.getPosition());
        row.addProperty("department", employee.getDepartment());
        row.addProperty("mode", employee.getWorkMode().name());
        row.addProperty("salary", employee.getSalary());
        if (employee instanceof ContractEmployee contract) {
            row.addProperty("contractMonths", contract.getContractMonths());
        }
        if (employee instanceof FullTimeEmployee staff) {
            row.addProperty("vacationDays", staff.getVacationDays());
        }
        if (employee instanceof ProjectEmployee project) {
            row.addProperty("projectName", project.getProjectName());
        }
        if (employee instanceof TeamLead lead) {
            row.addProperty("directReports", lead.getDirectReports());
        }
        return row;
    }

    /** Вибирає конструктор лише з п’яти підтримуваних типів. */
    Employee decode(JsonElement element) {
        if (element == null || !element.isJsonObject()) {
            throw new IllegalArgumentException("Очікувався об’єкт працівника.");
        }
        JsonObject row = element.getAsJsonObject();
        String type = text(row, "type");
        String name = text(row, "fullName");
        String position = text(row, "position");
        String department = text(row, "department");
        WorkMode mode = WorkMode.valueOf(text(row, "mode"));
        String amount = number(row, "salary");
        if (!amount.matches("-?[0-9]+([.][0-9]+)?")) {
            throw new IllegalArgumentException("Некоректний формат зарплати.");
        }
        BigDecimal pay = new BigDecimal(amount);
        return switch (type) {
            case "Employee" -> new Employee(name, position, pay, department, mode);
            case "ContractEmployee" -> new ContractEmployee(name, position, pay,
                    department, mode, integer(row, "contractMonths"));
            case "FullTimeEmployee" -> new FullTimeEmployee(name, position, pay,
                    department, mode, integer(row, "vacationDays"));
            case "ProjectEmployee" -> new ProjectEmployee(name, position, pay,
                    department, mode, integer(row, "contractMonths"), text(row, "projectName"));
            case "TeamLead" -> new TeamLead(name, position, pay, department, mode,
                    integer(row, "vacationDays"), integer(row, "directReports"));
            default -> throw new IllegalArgumentException("Невідомий тип: " + type);
        };
    }

    /** Перевіряє наявність текстового поля. */
    private String text(JsonObject row, String key) {
        JsonElement value = row.get(key);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException("Потрібен текст у полі " + key);
        }
        return value.getAsString();
    }

    /** Читає число без перетворення на double. */
    private String number(JsonObject row, String key) {
        JsonElement value = row.get(key);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("Потрібне число у полі " + key);
        }
        return value.getAsString();
    }

    /** Відхиляє дробові числа та значення поза діапазоном int. */
    private int integer(JsonObject row, String key) {
        return Integer.parseInt(number(row, key));
    }
}
