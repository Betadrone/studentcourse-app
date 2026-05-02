package com.Ashhad.studentcourse.service;

import com.Ashhad.studentcourse.entity.Course;
import com.Ashhad.studentcourse.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get course by ID
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // Save or update a course
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    // Delete a course
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    // Get courses by department
    public List<Course> getCoursesByDepartment(String department) {
        return courseRepository.findByDepartment(department);
    }

    // Get courses that have at least one enrolled student (uses custom JOIN query)
    public List<Course> getCoursesWithEnrolledStudents() {
        return courseRepository.findCoursesWithEnrolledStudents();
    }
}