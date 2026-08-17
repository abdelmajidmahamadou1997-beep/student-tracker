package ru.labs;

/**
 * Постановка задачи:
 * Разработать программу для учёта успеваемости студентов группы.
 * Программа должна:
 *  - позволять добавлять студентов и их оценки за сессию (от 1 до 5);
 *  - вычислять средний балл каждого студента;
 *  - определять результат сдачи сессии (зачёт/незачёт) по среднему баллу
 *    (порог — 4.0);
 *  - выводить итоговый отчёт по группе.
 *
 * Задание 1: репозиторий на GitHub, решение на Java с использованием
 * 3-4 классов (Main, Student, GradeCalculator, StudentService).
 */
public class Main {

    public static void main(String[] args) {
        StudentRepository repository = new InMemoryStudentRepository();
        GradeCalculator calculator = new GradeCalculator();
        StudentService service = new StudentService(repository, calculator);

        Student alice = new Student("Иванова Алиса");
        alice.addGrade(5);
        alice.addGrade(4);
        alice.addGrade(5);

        Student bob = new Student("Петров Борис");
        bob.addGrade(3);
        bob.addGrade(3);
        bob.addGrade(4);

        service.addStudent(alice);
        service.addStudent(bob);

        System.out.print(service.buildReport());
    }
}
