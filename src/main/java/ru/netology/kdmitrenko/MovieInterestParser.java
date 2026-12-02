package ru.netology.kdmitrenko;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MovieInterestParser {

    private static final Pattern FIELD_PATTERN = Pattern.compile("\"([^\"]*)\"|([^,]+)");

    public MovieInterest parseLine(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Пустая строка CSV");
        }

        Matcher matcher = FIELD_PATTERN.matcher(line);
        List<String> fields = new ArrayList<>();
        while (matcher.find()) {
            String quoted = matcher.group(1);
            fields.add(quoted != null ? quoted : matcher.group(2));
        }
        if (fields.size() != MovieInterest.EXPECTED_FIELDS_COUNT) {
            throw new IllegalArgumentException("Ожидалось полей: " + MovieInterest.EXPECTED_FIELDS_COUNT
                    + ", найдено: " + fields.size());
        }

        MovieInterest record = new MovieInterest(
                Integer.parseInt(fields.get(0)),
                fields.get(1),
                fields.get(2),
                fields.get(3),
                Double.parseDouble(fields.get(4)),
                Double.parseDouble(fields.get(5))
        );
        record.setHobbies(fields.get(6));
        record.setFavoriteGameGenre(fields.get(7));
        record.setFavoriteMusicGenre(fields.get(8));
        record.setFearTolerance(parseDouble(fields.get(9)));
        record.setRiskTolerance(parseDouble(fields.get(10)));
        record.setHumorPreference(parseDouble(fields.get(11)));
        record.setOpennessScore(parseDouble(fields.get(12)));
        record.setRomanceInterest(parseDouble(fields.get(13)));
        record.setSocialMediaHoursPerDay(parseDouble(fields.get(14)));
        record.setPreferredLanguage(fields.get(15));
        record.setRelationshipStatus(fields.get(16));
        record.setFavoriteSeason(fields.get(17));
        record.setSleepPattern(fields.get(18));
        record.setEducationLevel(fields.get(19));
        record.setOccupation(fields.get(20));
        record.setIncomeBracket(fields.get(21));
        record.setPreferredStreamingPlatform(fields.get(22));
        record.setPreferredWatchTime(fields.get(23));
        record.setViewingCompanion(fields.get(24));
        record.setSnackPreference(fields.get(25));
        record.setPreferredDevice(fields.get(26));
        record.setPreferredMovieLength(fields.get(27));
        record.setFavoriteMovieEra(fields.get(28));
        record.setExerciseFrequency(fields.get(29));
        record.setPetOwnership(fields.get(30));
        record.setStreamingSubscriptionsCount(Integer.parseInt(fields.get(31)));
        record.setTravelFrequency(fields.get(32));
        record.setBookReadingFrequency(fields.get(33));
        record.setRecommendedMovieGenre(fields.get(34));
        return record;
    }

    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Некорректное число: " + value, exception);
        }
    }
}
