package ua.kochura.java.lr5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class StudentRepository {
    private static final String FIND_BY_MONTH = """
            SELECT id, last_name, first_name, patronymic, birth_date, record_book
            FROM students
            WHERE EXTRACT(MONTH FROM birth_date) = ?
            ORDER BY EXTRACT(DAY FROM birth_date), id
            """;

    private final Connection connection;

    public StudentRepository(Connection connection) {
        this.connection = connection;
    }

    public List<Student> findByBirthMonth(int month) throws SQLException {
        List<Student> students = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(FIND_BY_MONTH)) {
            statement.setInt(1, month);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    students.add(new Student(rows.getInt("id"), rows.getString("last_name"),
                            rows.getString("first_name"), rows.getString("patronymic"),
                            rows.getObject("birth_date", LocalDate.class), rows.getString("record_book")));
                }
            }
        }
        return students;
    }
}
