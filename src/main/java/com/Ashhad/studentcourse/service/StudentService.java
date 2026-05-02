package com.Ashhad.studentcourse.service;

import com.Ashhad.studentcourse.entity.Course;
import com.Ashhad.studentcourse.entity.Student;
import com.Ashhad.studentcourse.repository.CourseRepository;
import com.Ashhad.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Save or update a student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Delete a student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Get students by major
    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findByMajor(major);
    }

    // Get students enrolled in any course (uses custom JOIN query)
    public List<Student> getStudentsEnrolledInAnyCourse() {
        return studentRepository.findStudentsEnrolledInAnyCourse();
    }

    // Enroll a student in a course
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Optional<Student> student = studentRepository.findById(studentId);
        Optional<Course> course = courseRepository.findById(courseId);

        if (student.isPresent() && course.isPresent()) {
            student.get().getCourses().add(course.get());
            studentRepository.save(student.get());
        }
    }
}