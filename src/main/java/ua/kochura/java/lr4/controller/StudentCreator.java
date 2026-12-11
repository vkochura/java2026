package ua.kochura.java.lr4.controller;

import java.util.List;
import ua.kochura.java.lr4.model.Sex;
import ua.kochura.java.lr4.model.Student;

public final class StudentCreator {
    public List<Student> createPair(String path) {
        return List.of(
                new Student("Олена", "Коваль-" + path, "Ігорівна", Sex.FEMALE),
                new Student("Андрій", "Шевченко-" + path, "Петрович", Sex.MALE)
        );
    }
}
