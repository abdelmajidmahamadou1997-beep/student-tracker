package ru.labs;

import java.util.List;

/**
 * Абстракция хранилища студентов.
 * Позволяет заменять реализацию (в памяти, БД, файл) и подменять
 * поведение в тестах (см. Задание 4, Mockito).
 */
public interface StudentRepository {

    void save(Student student);

    List<Student> findAll();
}
