package ua.kochura.java.lr3.controller;

import java.util.List;
import ua.kochura.java.lr3.model.Sex;
import ua.kochura.java.lr3.model.Student;

public final class StudentCreator {
    public List<Student> createPair(String path) {
        return List.of(
                new Student("Олена", "Коваль-" + path, "Ігорівна", Sex.FEMALE),
                new Student("Андрій", "Шевченко-" + path, "Петрович", Sex.MALE)
        );
    }
}
