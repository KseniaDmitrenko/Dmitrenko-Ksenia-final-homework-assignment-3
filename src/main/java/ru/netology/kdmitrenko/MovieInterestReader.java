package ru.netology.kdmitrenko;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MovieInterestReader {

    private static final String DATA_FILE = "people_movie_interest_1.csv";

    public List<String> readLines() throws IOException {
        InputStream in = MovieInterestReader.class.getClassLoader().getResourceAsStream(DATA_FILE);
        if (in == null) {
            throw new IOException("Файл " + DATA_FILE + " не найден в ресурсах проекта");
        }
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String header = reader.readLine();
            if (header == null || header.isBlank()) {
                throw new IOException("CSV-файл не содержит заголовка");
            }
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    System.err.println("Пропущена пустая строка №" + lineNumber);
                    continue;
                }
                lines.add(line);
            }
        }
        return lines;
    }
}
