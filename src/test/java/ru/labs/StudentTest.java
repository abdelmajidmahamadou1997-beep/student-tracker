package ru.labs;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void createsStudentWithValidName() {
        Student s = new Student("Иванов Иван");
        assertEquals("Иванов Иван", s.getName());
        assertTrue(s.getGrades().isEmpty());
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Student("  "));
    }

    @Test
    void rejectsNullName() {
        assertThrows(IllegalArgumentException.class, () -> new Student(null));
    }

    @Test
    void addsValidGrade() {
        Student s = new Student("Петров Пётр");
        s.addGrade(5);
        assertEquals(1, s.getGrades().size());
        assertEquals(5, s.getGrades().get(0));
    }

    @Test
    void rejectsInvalidGrade() {
        Student s = new Student("Сидоров Сидор");
        assertThrows(IllegalArgumentException.class, () -> s.addGrade(0));
        assertThrows(IllegalArgumentException.class, () -> s.addGrade(6));
    }

    @Test
    void toStringContainsNameAndGrades() {
        Student s = new Student("Анна");
        s.addGrade(4);
        assertTrue(s.toString().contains("Анна"));
        assertTrue(s.toString().contains("4"));
    }
}
