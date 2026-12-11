package ua.kochura.java.lr4.controller;

import ua.kochura.java.lr4.model.Human;
import ua.kochura.java.lr4.model.Sex;

final class DemoPeople {
    private DemoPeople() {}

    static Human head(String path) {
        return new Human("Олексій", "Керівник-" + path, "Іванович", Sex.MALE);
    }
}
