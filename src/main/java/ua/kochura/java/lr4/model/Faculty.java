package ua.kochura.java.lr4.model;

import java.util.List;

public final class Faculty extends Unit<Department> {
    public Faculty(String name, Human head, List<Department> members) {
        super(name, head, members);
    }
}
