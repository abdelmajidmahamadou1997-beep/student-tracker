package ru.labs;

import java.util.ArrayList;
import java.util.List;

/**
 * Модель студента: имя и список оценок за сессию.
 */
public class Student {

    private final String name;
    private final List<Integer> grades = new ArrayList<>();

    public Student(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя студента не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addGrade(int grade) {
        if (grade < 1 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 1 до 5");
        }
        grades.add(grade);
    }

    public List<Integer> getGrades() {
        return grades;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', grades=" + grades + "}";
    }
}
