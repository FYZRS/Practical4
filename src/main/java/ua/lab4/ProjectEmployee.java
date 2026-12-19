package ua.lab4;

import java.math.BigDecimal;

/** Контрактний працівник, закріплений за конкретним проєктом. */
public final class ProjectEmployee extends ContractEmployee {
    private final String projectName;

    /** Зберігає назву проєкту після перевірки умов контракту. */
    public ProjectEmployee(String fullName, String position, BigDecimal salary,
            String department, WorkMode mode, int months, String projectName) {
        super(fullName, position, salary, department, mode, months);
        if (projectName == null || projectName.isBlank()) {
            throw new IllegalArgumentException("Вкажіть назву проєкту.");
        }
        this.projectName = projectName.strip();
    }

    /** Повертає назву проєкту. */
    public String getProjectName() {
        return projectName;
    }

    /** Обчислює оплату за весь строк за поточною місячною ставкою. */
    public BigDecimal getContractTotal() {
        return getSalary().multiply(BigDecimal.valueOf(getContractMonths()));
    }

    /** Додає назву проєкту й загальну суму до умов контракту. */
    @Override
    public String toString() {
        return super.toString() + ", проєкт: " + projectName
                + ", за контрактом: " + getContractTotal().toPlainString() + " грн";
    }

    /** Враховує проєкт під час порівняння працівників. */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && projectName.equals(((ProjectEmployee) obj).projectName);
    }

    /** Включає назву проєкту до хешу. */
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + projectName.hashCode();
    }
}
