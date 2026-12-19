package ua.lab4;

import java.math.BigDecimal;

/** Працівник за контрактом. Додаткове поле — строк контракту в місяцях. */
public final class ContractEmployee extends Employee {
    private final int contractMonths;

    /** Перевіряє загальні дані та додатковий параметр працівника. */
    public ContractEmployee(String fullName, String position, BigDecimal salary,
            String department, WorkMode mode, int contractMonths) {
        super(fullName, position, salary, department, mode);
        if (contractMonths < 1) {
            throw new IllegalArgumentException("Строк контракту має бути додатним.");
        }
        this.contractMonths = contractMonths;
    }

    /** Повертає строк контракту в місяцях. */
    public int getContractMonths() {
        return contractMonths;
    }

    /** Доповнює спільні дані працівника відомостями про умови роботи. */
    @Override
    public String toString() {
        return super.toString() + ", контракт: " + contractMonths + " міс.";
    }

    /** Порівнює базові поля та строк контракту в місяцях. */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj) && contractMonths == ((ContractEmployee) obj).contractMonths;
    }

    /** Враховує додаткове поле під час обчислення хешу. */
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + contractMonths;
    }
}
