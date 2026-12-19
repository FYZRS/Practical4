package ua.lab4;

/** Доступні формати роботи працівника. */
public enum WorkMode {
    /** Робота в офісі. */
    OFFICE("офіс"),
    /** Робота поза офісом. */
    REMOTE("дистанційно"),
    /** Поєднання офісної та дистанційної роботи. */
    HYBRID("гібридно");

    private final String label;

    /** Зберігає українську назву формату. */
    WorkMode(String label) {
        this.label = label;
    }

    /** Повертає назву для меню та списку. */
    @Override
    public String toString() {
        return label;
    }
}
