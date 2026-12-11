package ua.kochura.java.lr4.controller;

import java.util.List;
import ua.kochura.java.lr4.model.Faculty;

public final class FacultyCreator {
    private final DepartmentCreator children = new DepartmentCreator();

    public Faculty create(String path) {
        return new Faculty("Факультет " + path, DemoPeople.head(path), List.of(children.create(path + "-1"), children.create(path + "-2")));
    }
}
