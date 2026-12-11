package ua.kochura.java.lr4.model;

import java.util.List;

public final class Group extends Unit<Student> {
    public Group(String name, Human head, List<Student> members) {
        super(name, head, members);
    }
}
