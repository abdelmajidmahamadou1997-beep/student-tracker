package ru.labs;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @Test
    void computesAverageCorrectly() {
        double avg = calculator.average(List.of(5, 4, 3));
        assertEquals(4.0, avg, 0.0001);
    }

    @Test
    void averageOfEmptyListIsZero() {
        assertEquals(0.0, calculator.average(List.of()));
    }

    @Test
    void averageOfNullIsZero() {
        assertEquals(0.0, calculator.average(null));
    }

    @Test
    void verdictIsPassWhenAtThreshold() {
        assertEquals("зачёт", calculator.verdict(4.0));
    }

    @Test
    void verdictIsPassAboveThreshold() {
        assertEquals("зачёт", calculator.verdict(4.5));
    }

    @Test
    void verdictIsFailBelowThreshold() {
        assertEquals("незачёт", calculator.verdict(3.9));
    }
}
