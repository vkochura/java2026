package ua.kochura.java.lr4;

import java.nio.file.Path;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import ua.kochura.java.lr4.model.University;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

public class JsonManagerTest {
    @Rule public TemporaryFolder directory = new TemporaryFolder();

    @Test
    public void preservesEveryLevelAfterSavingAndReading() throws Exception {
        University oldUniversity = Run.createTypycalUniversity();
        Path file = directory.newFile("university.json").toPath();
        JsonManager manager = new JsonManager();

        manager.write(file, oldUniversity);
        University newUniversity = manager.read(file);

        assertNotSame(oldUniversity, newUniversity);
        assertEquals(oldUniversity, newUniversity);
        assertEquals(2, newUniversity.members().size());
        newUniversity.members().forEach(faculty -> {
            assertEquals(2, faculty.members().size());
            faculty.members().forEach(department -> {
                assertEquals(2, department.members().size());
                department.members().forEach(group -> assertEquals(2, group.members().size()));
            });
        });
    }
}
