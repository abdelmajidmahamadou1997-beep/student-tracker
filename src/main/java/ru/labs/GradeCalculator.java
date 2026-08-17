package ru.labs;

import java.util.List;

/**
 * Вычисление среднего балла и определение результата сессии.
 */
public class GradeCalculator {

    public static final double PASS_THRESHOLD = 4.0;

    public double average(List<Integer> grades) {
        if (grades == null || grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    public String verdict(double average) {
        return average >= PASS_THRESHOLD ? "зачёт" : "незачёт";
    }
}
