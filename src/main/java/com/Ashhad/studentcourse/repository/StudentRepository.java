package com.Ashhad.studentcourse.repository;

import com.Ashhad.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find students by major
    List<Student> findByMajor(String major);

    // Custom JPQL query — inner join between Student and Course
    @Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c")
    List<Student> findStudentsEnrolledInAnyCourse();
}