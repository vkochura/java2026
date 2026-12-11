package ua.kochura.java.lr3.controller;

import java.util.List;
import ua.kochura.java.lr3.model.Department;

public final class DepartmentCreator {
    private final GroupCreator children = new GroupCreator();

    public Department create(String path) {
        return new Department("Кафедра " + path, DemoPeople.head(path), List.of(children.create(path + "-1"), children.create(path + "-2")));
    }
}
