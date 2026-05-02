package com.Ashhad.studentcourse;

import com.Ashhad.studentcourse.entity.Course;
import com.Ashhad.studentcourse.repository.CourseRepository;
import com.Ashhad.studentcourse.service.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void testGetAllCourses_returnsAllCourses() {
        List<Course> mockCourses = List.of(
                new Course("Intro to Programming", "CS101", 3, "Computer Science"),
                new Course("Calculus I", "MATH101", 4, "Mathematics")
        );
        when(courseRepository.findAll()).thenReturn(mockCourses);

        List<Course> result = courseService.getAllCourses();

        assertEquals(2, result.size());
        verify(courseRepository, times(1)).findAll();
    }

    @Test
    void testGetCourseById_found() {
        Course course = new Course("Intro to Programming", "CS101", 3, "Computer Science");
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        Optional<Course> result = courseService.getCourseById(1L);

        assertTrue(result.isPresent());
        assertEquals("CS101", result.get().getCode());
    }

    @Test
    void testGetCourseById_notFound() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Course> result = courseService.getCourseById(99L);

        assertFalse(result.isPresent());
    }

    @Test
    void testSaveCourse_callsRepository() {
        Course course = new Course("Intro to Programming", "CS101", 3, "Computer Science");
        when(courseRepository.save(course)).thenReturn(course);

        Course saved = courseService.saveCourse(course);

        assertNotNull(saved);
        verify(courseRepository, times(1)).save(course);
    }

    @Test
    void testDeleteCourse_callsRepository() {
        courseService.deleteCourse(1L);
        verify(courseRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetCoursesByDepartment_returnsCorrectCourses() {
        List<Course> mockCourses = List.of(
                new Course("Intro to Programming", "CS101", 3, "Computer Science"),
                new Course("Data Structures", "CS201", 3, "Computer Science")
        );
        when(courseRepository.findByDepartment("Computer Science")).thenReturn(mockCourses);

        List<Course> result = courseService.getCoursesByDepartment("Computer Science");

        assertEquals(2, result.size());
        verify(courseRepository, times(1)).findByDepartment("Computer Science");
    }
}