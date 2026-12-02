package ru.netology.kdmitrenko;

import java.util.List;
import java.util.Locale;

public abstract class Calculation<T extends Number> {

    private final String name;

    protected Calculation(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract T calculate(List<T> data);

    public void print(List<T> data) {
        Number result = calculate(data);
        System.out.printf(Locale.US, "%s: %.2f%n", name, result.doubleValue());
    }
}
