package com.Ashhad.studentcourse;

import com.Ashhad.studentcourse.entity.Student;
import com.Ashhad.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();

        entityManager.persist(new Student("Alice", "Johnson", "alice@university.com", 20, "Computer Science"));
        entityManager.persist(new Student("Bob", "Smith", "bob@university.com", 22, "Mathematics"));
        entityManager.persist(new Student("Carol", "Williams", "carol@university.com", 21, "Computer Science"));
        entityManager.flush();
    }

    @Test
    void testFindAll_returnsAllStudents() {
        List<Student> students = studentRepository.findAll();
        assertEquals(3, students.size());
    }

    @Test
    void testFindByMajor_returnsCorrectStudents() {
        List<Student> csStudents = studentRepository.findByMajor("Computer Science");
        assertEquals(2, csStudents.size());
        assertTrue(csStudents.stream().allMatch(s -> s.getMajor().equals("Computer Science")));
    }

    @Test
    void testFindByMajor_noMatch_returnsEmpty() {
        List<Student> result = studentRepository.findByMajor("History");
        assertTrue(result.isEmpty());
    }

    @Test
    void testSaveStudent_persistsCorrectly() {
        Student newStudent = new Student("David", "Brown", "david@university.com", 23, "Physics");
        Student saved = studentRepository.save(newStudent);

        assertNotNull(saved.getId());
        assertEquals("david@university.com", saved.getEmail());
    }

    @Test
    void testFindById_returnsCorrectStudent() {
        Student student = new Student("Emma", "Davis", "emma@university.com", 20, "Economics");
        Student persisted = entityManager.persist(student);
        entityManager.flush();

        Optional<Student> found = studentRepository.findById(persisted.getId());
        assertTrue(found.isPresent());
        assertEquals("Emma", found.get().getFirstName());
    }

    @Test
    void testDeleteStudent_removesFromDatabase() {
        Student student = new Student("Temp", "User", "temp@university.com", 18, "Test");
        Student persisted = entityManager.persist(student);
        entityManager.flush();

        studentRepository.deleteById(persisted.getId());
        Optional<Student> deleted = studentRepository.findById(persisted.getId());
        assertFalse(deleted.isPresent());
    }
}