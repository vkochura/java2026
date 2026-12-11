package ua.kochura.java.lr3.model;

import java.util.List;

public final class Department extends Unit<Group> {
    public Department(String name, Human head, List<Group> members) {
        super(name, head, members);
    }
}
