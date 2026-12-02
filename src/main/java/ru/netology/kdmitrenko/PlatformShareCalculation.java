package ru.netology.kdmitrenko;

import java.util.List;

public class PlatformShareCalculation extends Calculation<Double> {

    public PlatformShareCalculation() {
        super("Доля платформы");
    }

    @Override
    public Double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        double matches = 0.0;
        int count = 0;
        for (Double value : data) {
            if (value == null) {
                continue;
            }
            matches += value;
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return 100.0 * matches / count;
    }
}
