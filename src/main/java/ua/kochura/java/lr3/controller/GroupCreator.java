package ua.kochura.java.lr3.controller;

import ua.kochura.java.lr3.model.Group;

public final class GroupCreator {
    private final StudentCreator children = new StudentCreator();

    public Group create(String path) {
        return new Group("Група " + path, DemoPeople.head(path), children.createPair(path));
    }
}
