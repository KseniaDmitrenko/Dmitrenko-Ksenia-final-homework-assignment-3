package ru.netology.kdmitrenko;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    private static final String REPORT_FILE = "movie_interest_report.txt";

    public static void main(String[] args) {
        try {
            runApplication();
        } catch (IOException exception) {
            System.err.println("Ошибка чтения данных: " + exception.getMessage());
        } finally {
            System.out.println();
            System.out.println("Программа завершила работу");
        }
    }

    private static void runApplication() throws IOException {
        MovieInterestRepository repository = new MovieInterestRepository();
        MovieInterestParser parser = new MovieInterestParser();
        MovieInterestReader reader = new MovieInterestReader();
        Analyzer analyzer = new MovieInterestService(repository);

        for (MovieInterest record : parseRecords(reader.readLines(), parser)) {
            repository.create(record);
        }

        demonstrateCrud(repository);
        printCalculations(repository, analyzer);

        Collection<MovieInterest> records = repository.findAll();
        List<String> report = buildReport(records, analyzer);
        for (String line : report) {
            System.out.println(line);
        }
        saveReport(report);
    }

    private static List<MovieInterest> parseRecords(List<String> lines, MovieInterestParser parser) {
        List<MovieInterest> records = new ArrayList<>();
        for (String line : lines) {
            try {
                records.add(parser.parseLine(line));
            } catch (IllegalArgumentException exception) {
                System.err.println("Пропущена повреждённая строка: " + exception.getMessage());
            }
        }
        return records;
    }

    private static void demonstrateCrud(MovieInterestRepository repository) {
        MovieInterest found = repository.findById("1");
        System.out.println("[findById] id=1: " + (found == null ? "не найден" : found.getAgeGroup()));

        MovieInterest added = new MovieInterest(6001, "Adult (26-40)", "Male", "Introvert", 5.0, 2.5);
        added.setPreferredStreamingPlatform("Netflix");
        repository.create(added);
        System.out.println("[create] добавлен участник id=6001");

        MovieInterest updated = new MovieInterest(6001, "Adult (26-40)", "Female", "Extrovert", 7.0, 4.0);
        updated.setPreferredStreamingPlatform("Disney+");
        MovieInterest previous = repository.update("6001", updated);
        System.out.println("[update] платформа была: " + previous.getPreferredStreamingPlatform()
                + ", стала: " + repository.findById("6001").getPreferredStreamingPlatform());

        MovieInterest removed = repository.delete("6001");
        System.out.println("[delete] удалён участник id=" + removed.getPersonId());
    }

    private static void printCalculations(MovieInterestRepository repository, Analyzer analyzer) {
        List<Double> stressLevels = new ArrayList<>();
        for (MovieInterest record : repository.findAll()) {
            stressLevels.add(record.getStressLevel());
        }
        System.out.println();
        for (Calculation<Double> calculation : analyzer.getCalculations()) {
            calculation.print(stressLevels);
        }
    }

    private static List<String> buildReport(Collection<MovieInterest> records, Analyzer analyzer) {
        List<String> report = new ArrayList<>();
        report.add("=== Отчёт по опросу «Интересы к кино» ===");
        report.add(String.format(Locale.US, "Всего участников: %d", records.size()));
        report.add("");

        Map<String, Integer> counts = analyzer.countByPlatform();
        report.add(String.format(Locale.US, "%-20s %10s %12s", "Платформа", "Участников", "Доля, %"));
        for (String platform : analyzer.getUniquePlatforms()) {
            report.add(String.format(Locale.US, "%-20s %10d %11.2f%%",
                    platform, counts.get(platform), analyzer.getPlatformSharePercent(platform)));
        }

        report.add("");
        report.add(String.format(Locale.US, "Средний уровень стресса: %.2f", analyzer.getAverageStress()));
        report.add(String.format(Locale.US, "Максимальный уровень стресса: %.2f", analyzer.getMaxStress()));

        List<MovieInterest> highStress = analyzer.getPersonsWithHighStress(8.0);
        report.add(String.format(Locale.US, "Участников со стрессом >= 8.0: %d", highStress.size()));
        report.add("");
        report.add("Топ-5 участников с высоким стрессом:");
        report.add(String.format(Locale.US, "%8s %-20s %-10s %8s %-30s %s",
                "id", "Возраст", "Пол", "Стресс", "Хобби", "Жанр кино"));
        for (MovieInterest record : analyzer.getPersonsWithHighStress(8.0, 5)) {
            report.add(String.format(Locale.US, "%8d %-20s %-10s %8.2f %-30s %s",
                    record.getPersonId(), record.getAgeGroup(), record.getGender(),
                    record.getStressLevel(), record.getHobbies(), record.getRecommendedMovieGenre()));
        }
        return report;
    }

    private static void saveReport(List<String> report) {
        Path path = Path.of(REPORT_FILE);
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
            for (String line : report) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Отчёт сохранён в файл: " + path.toAbsolutePath());
        } catch (IOException exception) {
            throw new UncheckedIOException("Не удалось сохранить отчёт", exception);
        }
    }
}
