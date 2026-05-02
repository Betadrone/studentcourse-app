package com.Ashhad.studentcourse;

import com.Ashhad.studentcourse.entity.Student;
import com.Ashhad.studentcourse.repository.StudentRepository;
import com.Ashhad.studentcourse.service.StudentService;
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
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testGetAllStudents_returnsAllStudents() {
        List<Student> mockStudents = List.of(
                new Student("Alice", "Johnson", "alice@university.com", 20, "CS"),
                new Student("Bob", "Smith", "bob@university.com", 22, "Math")
        );
        when(studentRepository.findAll()).thenReturn(mockStudents);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    void testGetStudentById_found() {
        Student student = new Student("Alice", "Johnson", "alice@university.com", 20, "CS");
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Optional<Student> result = studentService.getStudentById(1L);

        assertTrue(result.isPresent());
        assertEquals("Alice", result.get().getFirstName());
    }

    @Test
    void testGetStudentById_notFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Student> result = studentService.getStudentById(99L);

        assertFalse(result.isPresent());
    }

    @Test
    void testSaveStudent_callsRepository() {
        Student student = new Student("Alice", "Johnson", "alice@university.com", 20, "CS");
        when(studentRepository.save(student)).thenReturn(student);

        Student saved = studentService.saveStudent(student);

        assertNotNull(saved);
        verify(studentRepository, times(1)).save(student);
    }

    @Test
    void testDeleteStudent_callsRepository() {
        studentService.deleteStudent(1L);
        verify(studentRepository, times(1)).deleteById(1L);
    }
}