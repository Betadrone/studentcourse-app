package com.Ashhad.studentcourse.repository;

import com.Ashhad.studentcourse.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Find courses by department
    List<Course> findByDepartment(String department);

    // Custom JPQL query — inner join between Course and Student
    @Query("SELECT DISTINCT c FROM Course c INNER JOIN c.students s")
    List<Course> findCoursesWithEnrolledStudents();

}
