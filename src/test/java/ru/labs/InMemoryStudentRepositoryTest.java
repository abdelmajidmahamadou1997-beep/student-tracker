package ru.labs;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryStudentRepositoryTest {

    @Test
    void savesAndReturnsStudents() {
        InMemoryStudentRepository repo = new InMemoryStudentRepository();
        Student s = new Student("Кузнецов Кузьма");

        repo.save(s);

        assertEquals(1, repo.findAll().size());
        assertEquals("Кузнецов Кузьма", repo.findAll().get(0).getName());
    }

    @Test
    void emptyRepositoryReturnsEmptyList() {
        InMemoryStudentRepository repo = new InMemoryStudentRepository();
        assertTrue(repo.findAll().isEmpty());
    }
}
