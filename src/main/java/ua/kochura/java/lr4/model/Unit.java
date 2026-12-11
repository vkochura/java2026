package ua.kochura.java.lr4.model;

import java.util.List;
import java.util.Objects;

public abstract class Unit<T> {
    private final String name;
    private final Human head;
    private final List<T> members;

    protected Unit(String name, Human head, List<T> members) {
        this.name = name;
        this.head = head;
        this.members = List.copyOf(members);
    }

    public String name() { return name; }
    public Human head() { return head; }
    public List<T> members() { return List.copyOf(members); }

    @Override
    public boolean equals(Object other) {
        if (other == null || getClass() != other.getClass()) return false;
        Unit<?> unit = (Unit<?>) other;
        return name.equals(unit.name) && head.equals(unit.head) && members.equals(unit.members);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, head, members);
    }
}
