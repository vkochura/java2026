package ua.kochura.java.lr4;

import ua.kochura.java.lr4.controller.UniversityCreator;
import ua.kochura.java.lr4.model.University;

public final class Run {
    public static void main(String[] args) {
        University university = createTypycalUniversity();
        System.out.println(university.name());
        university.members().forEach(faculty -> {
            System.out.println("  " + faculty.name());
            faculty.members().forEach(department -> {
                System.out.println("    " + department.name());
                department.members().forEach(group -> {
                    System.out.println("      " + group.name());
                    group.members().forEach(student -> System.out.println("        " + student.fullName()));
                });
            });
        });
    }

    public static University createTypycalUniversity() {
        return new UniversityCreator().create("1");
    }
}
