package ua.lab4;

/** Незмінний відділ, який може бути спільним для кількох працівників. */
public final class Department {
    private final String name;

    /** Створює відділ із непорожньою назвою. */
    public Department(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Вкажіть відділ.");
        }
        this.name = name.strip();
    }

    /** Повертає назву відділу. */
    public String getName() {
        return name;
    }

    /** Порівнює відділи за назвою. */
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Department other && name.equals(other.name);
    }

    /** Повертає хеш назви. */
    @Override
    public int hashCode() {
        return name.hashCode();
    }

    /** Повертає назву для списку працівників. */
    @Override
    public String toString() {
        return name;
    }
}
