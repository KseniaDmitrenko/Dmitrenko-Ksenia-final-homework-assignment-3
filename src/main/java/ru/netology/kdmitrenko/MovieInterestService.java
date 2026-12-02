package ru.netology.kdmitrenko;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MovieInterestService implements Analyzer {

    private final MovieInterestRepository repository;

    private final AverageStressCalculation averageStressCalculation = new AverageStressCalculation();
    private final MaxStressCalculation maxStressCalculation = new MaxStressCalculation();
    private final PlatformShareCalculation platformShareCalculation = new PlatformShareCalculation();
    private final List<Calculation<Double>> calculations = List.of(
            averageStressCalculation, maxStressCalculation
    );

    public MovieInterestService(MovieInterestRepository repository) {
        this.repository = repository;
    }

    @Override
    public double getPlatformSharePercent(String platform) {
        return getPlatformSharePercent(platform, true);
    }

    @Override
    public double getPlatformSharePercent(String platform, boolean ignoreCase) {
        if (platform == null) {
            return 0.0;
        }
        List<Double> matches = new ArrayList<>();
        for (MovieInterest record : repository.findAll()) {
            String current = record.getPreferredStreamingPlatform();
            boolean matched = ignoreCase ? platform.equalsIgnoreCase(current) : platform.equals(current);
            matches.add(matched ? 1.0 : 0.0);
        }
        return platformShareCalculation.calculate(matches);
    }

    @Override
    public Set<String> getUniquePlatforms() {
        Set<String> platforms = new LinkedHashSet<>();
        for (MovieInterest record : repository.findAll()) {
            platforms.add(record.getPreferredStreamingPlatform());
        }
        return platforms;
    }

    @Override
    public Map<String, Integer> countByPlatform() {
        Map<String, Integer> counts = new java.util.HashMap<>();
        for (MovieInterest record : repository.findAll()) {
            String platform = record.getPreferredStreamingPlatform();
            counts.put(platform, counts.getOrDefault(platform, 0) + 1);
        }
        return counts;
    }

    @Override
    public List<MovieInterest> getPersonsWithHighStress(double minStressLevel) {
        List<MovieInterest> matched = new ArrayList<>();
        for (MovieInterest record : repository.findAll()) {
            if (record.getStressLevel() >= minStressLevel) {
                matched.add(record);
            }
        }
        return matched;
    }

    @Override
    public List<MovieInterest> getPersonsWithHighStress(double minStressLevel, int limit) {
        List<MovieInterest> matched = getPersonsWithHighStress(minStressLevel);
        if (limit < 0 || limit >= matched.size()) {
            return matched;
        }
        return new ArrayList<>(matched.subList(0, limit));
    }

    @Override
    public double getAverageStress() {
        return averageStressCalculation.calculate(collectStressLevels());
    }

    @Override
    public double getMaxStress() {
        return maxStressCalculation.calculate(collectStressLevels());
    }

    @Override
    public List<Calculation<Double>> getCalculations() {
        return calculations;
    }

    private List<Double> collectStressLevels() {
        List<Double> stressLevels = new ArrayList<>();
        for (MovieInterest record : repository.findAll()) {
            stressLevels.add(record.getStressLevel());
        }
        return stressLevels;
    }
}
