package ua.lab4;

import java.math.BigDecimal;

/** Штатний працівник. Додаткове поле — кількість днів відпустки на рік. */
public final class FullTimeEmployee extends Employee {
    private final int vacationDays;

    /** Перевіряє загальні дані та додатковий параметр працівника. */
    public FullTimeEmployee(String fullName, String position, BigDecimal salary,
            String department, WorkMode mode, int vacationDays) {
        super(fullName, position, salary, department, mode);
        if (vacationDays < 0 || vacationDays > 365) {
            throw new IllegalArgumentException("Введіть кількість днів від 0 до 365.");
        }
        this.vacationDays = vacationDays;
    }

    /** Повертає кількість днів відпустки на рік. */
    public int getVacationDays() {
        return vacationDays;
    }

    /** Доповнює спільні дані працівника відомостями про умови роботи. */
    @Override
    public String toString() {
        return super.toString() + ", відпустка: " + vacationDays + " дн.";
    }

    /** Порівнює базові поля та кількість днів відпустки на рік. */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && vacationDays == ((FullTimeEmployee) obj).vacationDays;
    }

    /** Враховує додаткове поле під час обчислення хешу. */
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + vacationDays;
    }
}
