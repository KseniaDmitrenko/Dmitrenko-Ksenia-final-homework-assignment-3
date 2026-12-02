package ru.netology.kdmitrenko;

import java.util.List;

public class MaxStressCalculation extends Calculation<Double> {

    public MaxStressCalculation() {
        super("Максимальный уровень стресса");
    }

    @Override
    public Double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        double maximum = Double.NEGATIVE_INFINITY;
        for (Double value : data) {
            if (value == null) {
                continue;
            }
            maximum = Math.max(maximum, value);
        }
        return maximum == Double.NEGATIVE_INFINITY ? 0.0 : maximum;
    }
}
