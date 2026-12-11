package ua.kochura.java.lr5;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Objects;
import java.util.Scanner;
import org.h2.tools.RunScript;
import org.h2.tools.Server;

public final class Run {
    public static void main(String[] args) throws Exception {
        Path folder = Files.createDirectories(Path.of("data").toAbsolutePath());
        String db = folder.resolve("students").toString().replace('\\', '/');
        String user = "sa";
        String password = "";

        try (Connection local = DriverManager.getConnection("jdbc:h2:file:" + db, user, password);
             InputStreamReader sql = new InputStreamReader(
                     Objects.requireNonNull(Run.class.getResourceAsStream("/database.sql")),
                     StandardCharsets.UTF_8)) {
            RunScript.execute(local, sql);
        }

        Server server = Server.createTcpServer("-tcpPort", "0").start();
        try (Connection connection = DriverManager.getConnection(
                "jdbc:h2:tcp://localhost:" + server.getPort() + "/" + db, user, password)) {
            if (args.length == 1 && args[0].equals("--info")) {
                printDatabaseInfo(connection);
                return;
            }
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.print("Birth month (1-12): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Enter an integer from 1 to 12.");
                    return;
                }
                int month = scanner.nextInt();
                if (month < 1 || month > 12) {
                    System.out.println("Enter an integer from 1 to 12.");
                    return;
                }
                var students = new StudentRepository(connection).findByBirthMonth(month);
                if (students.isEmpty()) {
                    System.out.println("No students born in month " + month + ".");
                } else {
                    System.out.println("ID | Full name | Birth date | Record book");
                    students.forEach(System.out::println);
                }
            }
        } finally {
            server.stop();
        }
    }

    private static void printDatabaseInfo(Connection connection) throws Exception {
        System.out.println("DBMS: " + connection.getMetaData().getDatabaseProductName());
        System.out.println("Database: students | Schema: PUBLIC | User: "
                + connection.getMetaData().getUserName());
        System.out.println("Table: STUDENTS | Local TCP connection");
        try (var statement = connection.createStatement();
             var count = statement.executeQuery(
                     "SELECT COUNT(*) AS total, COUNT(CASE WHEN EXTRACT(MONTH FROM birth_date) = 6"
                     + " THEN 1 END) AS june FROM students")) {
            count.next();
            System.out.printf("Rows: %d | June birthdays: %d%n", count.getInt("total"), count.getInt("june"));
        }
        try (var columns = connection.getMetaData().getColumns(null, "PUBLIC", "STUDENTS", null)) {
            System.out.println("Column       | SQL type");
            while (columns.next()) {
                System.out.printf("%-12s | %s%n", columns.getString("COLUMN_NAME"),
                        columns.getString("TYPE_NAME"));
            }
        }
    }
}
