package ru.labs;

import java.util.ArrayList;
import java.util.List;

/**
 * Сервис учёта студентов: хранит список студентов и строит отчёт
 * по успеваемости группы (версия Задания 1, без внешнего хранилища).
 */
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private final GradeCalculator calculator = new GradeCalculator();

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return students;
    }

    public String buildReport() {
        StringBuilder sb = new StringBuilder("Отчёт по группе:\n");
        for (Student s : students) {
            double avg = calculator.average(s.getGrades());
            sb.append(String.format("  %s — средний балл %.2f (%s)%n",
                    s.getName(), avg, calculator.verdict(avg)));
        }
        return sb.toString();
    }
}
