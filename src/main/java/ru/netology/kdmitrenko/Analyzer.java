package ru.netology.kdmitrenko;

import java.util.List;

public interface Analyzer {

    double getPlatformSharePercent(String platform);

    double getPlatformSharePercent(String platform, boolean ignoreCase);

    java.util.Set<String> getUniquePlatforms();

    List<MovieInterest> getPersonsWithHighStress(double minStressLevel);

    List<MovieInterest> getPersonsWithHighStress(double minStressLevel, int limit);

    java.util.Map<String, Integer> countByPlatform();

    double getAverageStress();

    double getMaxStress();

    List<Calculation<Double>> getCalculations();
}
