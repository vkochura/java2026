package ua.kochura.java.lr3.controller;

import ua.kochura.java.lr3.model.Human;
import ua.kochura.java.lr3.model.Sex;

final class DemoPeople {
    private DemoPeople() {}

    static Human head(String path) {
        return new Human("Олексій", "Керівник-" + path, "Іванович", Sex.MALE);
    }
}
