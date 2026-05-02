package com.Ashhad.studentcourse;

import com.Ashhad.studentcourse.entity.Course;
import com.Ashhad.studentcourse.entity.Student;
import com.Ashhad.studentcourse.repository.CourseRepository;
import com.Ashhad.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {

        // Only seed if tables are empty
        if (courseRepository.count() > 0 || studentRepository.count() > 0) {
            System.out.println("Database already seeded — skipping.");
            return;
        }

        // ========== SEED COURSES (10 rows) ==========
        Course c1  = courseRepository.save(new Course("Introduction to Programming", "CS101", 3, "Computer Science"));
        Course c2  = courseRepository.save(new Course("Data Structures", "CS201", 3, "Computer Science"));
        Course c3  = courseRepository.save(new Course("Database Systems", "CS301", 3, "Computer Science"));
        Course c4  = courseRepository.save(new Course("Operating Systems", "CS401", 3, "Computer Science"));
        Course c5  = courseRepository.save(new Course("Calculus I", "MATH101", 4, "Mathematics"));
        Course c6  = courseRepository.save(new Course("Linear Algebra", "MATH201", 3, "Mathematics"));
        Course c7  = courseRepository.save(new Course("General Physics", "PHY101", 4, "Physics"));
        Course c8  = courseRepository.save(new Course("Technical Writing", "ENG201", 2, "English"));
        Course c9  = courseRepository.save(new Course("Intro to Economics", "ECON101", 3, "Economics"));
        Course c10 = courseRepository.save(new Course("Ethics in Technology", "HUM301", 2, "Humanities"));

        System.out.println("10 courses seeded.");

        // ========== SEED STUDENTS (10 rows) ==========
        Student s1 = new Student("Alice", "Johnson", "alice@university.com", 20, "Computer Science");
        s1.getCourses().addAll(List.of(c1, c2, c5));

        Student s2 = new Student("Bob", "Smith", "bob@university.com", 22, "Mathematics");
        s2.getCourses().addAll(List.of(c5, c6, c9));

        Student s3 = new Student("Carol", "Williams", "carol@university.com", 21, "Physics");
        s3.getCourses().addAll(List.of(c7, c5, c8));

        Student s4 = new Student("David", "Brown", "david@university.com", 23, "Computer Science");
        s4.getCourses().addAll(List.of(c1, c3, c4));

        Student s5 = new Student("Emma", "Davis", "emma@university.com", 20, "Economics");
        s5.getCourses().addAll(List.of(c9, c8, c10));

        Student s6 = new Student("Frank", "Miller", "frank@university.com", 24, "Computer Science");
        s6.getCourses().addAll(List.of(c2, c3, c4));

        Student s7 = new Student("Grace", "Wilson", "grace@university.com", 19, "Mathematics");
        s7.getCourses().addAll(List.of(c5, c6));

        Student s8 = new Student("Henry", "Moore", "henry@university.com", 22, "Physics");
        s8.getCourses().addAll(List.of(c7, c10));

        Student s9 = new Student("Isla", "Taylor", "isla@university.com", 21, "Humanities");
        s9.getCourses().addAll(List.of(c8, c10, c9));

        Student s10 = new Student("James", "Anderson", "james@university.com", 23, "Computer Science");
        s10.getCourses().addAll(List.of(c1, c2, c3, c4));

        studentRepository.saveAll(List.of(s1, s2, s3, s4, s5, s6, s7, s8, s9, s10));

        System.out.println("10 students seeded.");
        System.out.println("Data seeding complete!");
    }
}