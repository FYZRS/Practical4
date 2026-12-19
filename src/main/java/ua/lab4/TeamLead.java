package ua.lab4;

import java.math.BigDecimal;

/** Штатний керівник команди з безпосередніми підлеглими. */
public final class TeamLead extends FullTimeEmployee {
    private final int directReports;

    /** Приймає кількість підлеглих без урахування керівника. */
    public TeamLead(String fullName, String position, BigDecimal salary,
            String department, WorkMode mode, int vacationDays, int directReports) {
        super(fullName, position, salary, department, mode, vacationDays);
        if (directReports < 1) {
            throw new IllegalArgumentException("Вкажіть хоча б одного підлеглого.");
        }
        this.directReports = directReports;
    }

    /** Повертає кількість підлеглих. */
    public int getDirectReports() {
        return directReports;
    }

    /** Обчислює чисельність команди разом із керівником. */
    public long getTeamSize() {
        return directReports + 1L;
    }

    /** Доповнює дані штатного працівника чисельністю команди. */
    @Override
    public String toString() {
        return super.toString() + ", підлеглих: " + directReports
                + ", разом із керівником: " + getTeamSize();
    }

    /** Враховує кількість підлеглих під час порівняння. */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && directReports == ((TeamLead) obj).directReports;
    }

    /** Включає кількість підлеглих до хешу. */
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + directReports;
    }
}
