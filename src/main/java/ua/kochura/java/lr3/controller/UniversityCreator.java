package ua.kochura.java.lr3.controller;

import java.util.List;
import ua.kochura.java.lr3.model.University;

public final class UniversityCreator {
    private final FacultyCreator children = new FacultyCreator();

    public University create(String path) {
        return new University("Університет " + path, DemoPeople.head(path), List.of(children.create(path + "-1"), children.create(path + "-2")));
    }
}
