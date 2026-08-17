package ru.labs;

import java.util.ArrayList;
import java.util.List;

/**
 * Простая реализация хранилища студентов в оперативной памяти.
 */
public class InMemoryStudentRepository implements StudentRepository {

    private final List<Student> storage = new ArrayList<>();

    @Override
    public void save(Student student) {
        storage.add(student);
    }

    @Override
    public List<Student> findAll() {
        return storage;
    }
}
