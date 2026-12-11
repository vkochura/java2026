package ua.kochura.java.lr3.model;

import java.util.List;

public final class University extends Unit<Faculty> {
    public University(String name, Human head, List<Faculty> members) {
        super(name, head, members);
    }
}
