package ru.labs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Тесты StudentService с использованием Mockito: StudentRepository
 * замещается моком, чтобы изолировать логику сервиса от хранилища.
 */
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    private GradeCalculator calculator;
    private StudentService service;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
        service = new StudentService(repository, calculator);
    }

    @Test
    void addStudentDelegatesToRepository() {
        Student student = new Student("Иванов Иван");

        service.addStudent(student);

        verify(repository, times(1)).save(student);
    }

    @Test
    void groupAverageComputedFromRepositoryData() {
        Student a = new Student("A");
        a.addGrade(5);
        a.addGrade(5);
        Student b = new Student("B");
        b.addGrade(3);
        b.addGrade(3);

        when(repository.findAll()).thenReturn(List.of(a, b));

        assertEquals(4.0, service.groupAverage(), 0.0001);
    }

    @Test
    void groupAverageIsZeroWhenNoStudents() {
        when(repository.findAll()).thenReturn(List.of());

        assertEquals(0.0, service.groupAverage());
    }

    @Test
    void failingStudentsReturnsOnlyThoseBelowThreshold() {
        Student pass = new Student("Отличник");
        pass.addGrade(5);
        pass.addGrade(5);
        Student fail = new Student("Двоечник");
        fail.addGrade(2);
        fail.addGrade(3);

        when(repository.findAll()).thenReturn(List.of(pass, fail));

        List<String> failing = service.failingStudents();

        assertEquals(1, failing.size());
        assertEquals("Двоечник", failing.get(0));
    }

    @Test
    void topStudentReturnsHighestAverage() {
        Student low = new Student("Низкий");
        low.addGrade(3);
        Student high = new Student("Высокий");
        high.addGrade(5);

        when(repository.findAll()).thenReturn(List.of(low, high));

        Optional<Student> top = service.topStudent();

        assertTrue(top.isPresent());
        assertEquals("Высокий", top.get().getName());
    }

    @Test
    void topStudentIsEmptyWhenNoStudents() {
        when(repository.findAll()).thenReturn(List.of());

        assertTrue(service.topStudent().isEmpty());
    }

    @Test
    void buildReportContainsGroupAverageAndFailingList() {
        Student s = new Student("Тестов Тест");
        s.addGrade(3);

        when(repository.findAll()).thenReturn(List.of(s));

        String report = service.buildReport();

        assertTrue(report.contains("Тестов Тест"));
        assertTrue(report.contains("Средний балл по группе"));
        assertTrue(report.contains("Не сдали сессию"));
    }
}
