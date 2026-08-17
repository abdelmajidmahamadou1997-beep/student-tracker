package ru.labs;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Сервис учёта студентов. Использует {@link StudentRepository} для
 * хранения данных и {@link GradeCalculator} для расчётов.
 *
 * Улучшение (feature/2):
 *  - хранилище вынесено за пределы сервиса (Dependency Injection);
 *  - добавлен расчёт среднего балла по группе;
 *  - добавлен список студентов, не сдавших сессию.
 */
public class StudentService {

    private final StudentRepository repository;
    private final GradeCalculator calculator;

    public StudentService(StudentRepository repository, GradeCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public void addStudent(Student student) {
        repository.save(student);
    }

    public List<Student> getStudents() {
        return repository.findAll();
    }

    public double groupAverage() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Student s : students) {
            sum += calculator.average(s.getGrades());
        }
        return sum / students.size();
    }

    public List<String> failingStudents() {
        return repository.findAll().stream()
                .filter(s -> calculator.average(s.getGrades()) < GradeCalculator.PASS_THRESHOLD)
                .map(Student::getName)
                .collect(Collectors.toList());
    }

    /**
     * Улучшение (Задание 4): найти студента с наивысшим средним баллом.
     */
    public Optional<Student> topStudent() {
        return repository.findAll().stream()
                .max((a, b) -> Double.compare(
                        calculator.average(a.getGrades()),
                        calculator.average(b.getGrades())));
    }

    public String buildReport() {
        StringBuilder sb = new StringBuilder("Отчёт по группе:\n");
        for (Student s : repository.findAll()) {
            double avg = calculator.average(s.getGrades());
            sb.append(String.format("  %s — средний балл %.2f (%s)%n",
                    s.getName(), avg, calculator.verdict(avg)));
        }
        sb.append(String.format("Средний балл по группе: %.2f%n", groupAverage()));
        sb.append("Не сдали сессию: ").append(failingStudents()).append("\n");
        return sb.toString();
    }
}
