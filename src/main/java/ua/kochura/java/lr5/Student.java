package ua.kochura.java.lr5;

import java.time.LocalDate;

public record Student(int id, String lastName, String firstName, String patronymic,
                      LocalDate birthDate, String recordBook) {
    @Override
    public String toString() {
        return "%2d | %s %s %s | %s | %s".formatted(
                id, lastName, firstName, patronymic, birthDate, recordBook);
    }
}
