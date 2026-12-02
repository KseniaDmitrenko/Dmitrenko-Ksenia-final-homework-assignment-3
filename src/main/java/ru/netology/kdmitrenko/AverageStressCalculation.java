package ru.netology.kdmitrenko;

import java.util.List;

public class AverageStressCalculation extends Calculation<Double> {

    public AverageStressCalculation() {
        super("Средний уровень стресса");
    }

    @Override
    public Double calculate(List<Double> data) {
        if (data == null || data.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int count = 0;
        for (Double value : data) {
            if (value == null) {
                continue;
            }
            sum += value;
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }
}
