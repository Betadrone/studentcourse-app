package com.Ashhad.studentcourse;

import com.Ashhad.studentcourse.entity.Course;
import com.Ashhad.studentcourse.repository.CourseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CourseRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CourseRepository courseRepository;

    @BeforeEach
    void setUp() {
        // Clear and set up fresh test data before each test
        courseRepository.deleteAll();

        entityManager.persist(new Course("Introduction to Programming", "CS101", 3, "Computer Science"));
        entityManager.persist(new Course("Data Structures", "CS201", 3, "Computer Science"));
        entityManager.persist(new Course("Calculus I", "MATH101", 4, "Mathematics"));
        entityManager.flush();
    }

    @Test
    void testFindAll_returnsAllCourses() {
        List<Course> courses = courseRepository.findAll();
        assertEquals(3, courses.size());
    }

    @Test
    void testFindByDepartment_returnsCorrectCourses() {
        List<Course> csCourses = courseRepository.findByDepartment("Computer Science");
        assertEquals(2, csCourses.size());
        assertTrue(csCourses.stream().allMatch(c -> c.getDepartment().equals("Computer Science")));
    }

    @Test
    void testFindByDepartment_noMatch_returnsEmpty() {
        List<Course> result = courseRepository.findByDepartment("History");
        assertTrue(result.isEmpty());
    }

    @Test
    void testSaveCourse_persistsCorrectly() {
        Course newCourse = new Course("Ethics in Tech", "HUM301", 2, "Humanities");
        Course saved = courseRepository.save(newCourse);

        assertNotNull(saved.getId());
        assertEquals("HUM301", saved.getCode());
    }

    @Test
    void testFindById_returnsCorrectCourse() {
        Course course = new Course("Linear Algebra", "MATH201", 3, "Mathematics");
        Course persisted = entityManager.persist(course);
        entityManager.flush();

        Optional<Course> found = courseRepository.findById(persisted.getId());
        assertTrue(found.isPresent());
        assertEquals("MATH201", found.get().getCode());
    }

    @Test
    void testDeleteCourse_removesFromDatabase() {
        Course course = new Course("Temp Course", "TEMP101", 1, "Test");
        Course persisted = entityManager.persist(course);
        entityManager.flush();

        courseRepository.deleteById(persisted.getId());
        Optional<Course> deleted = courseRepository.findById(persisted.getId());
        assertFalse(deleted.isPresent());
    }
}