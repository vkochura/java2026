package ua.kochura.java.lr4;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import ua.kochura.java.lr4.model.University;

public final class JsonManager {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public String toJson(University university) {
        return gson.toJson(university);
    }

    public University fromJson(String json) {
        University university = gson.fromJson(json, University.class);
        if (university == null) throw new IllegalArgumentException("University is missing.");
        return university;
    }

    public void write(Path file, University university) throws IOException {
        Files.writeString(file, toJson(university), StandardCharsets.UTF_8);
    }

    public University read(Path file) throws IOException {
        return fromJson(Files.readString(file, StandardCharsets.UTF_8));
    }
}
