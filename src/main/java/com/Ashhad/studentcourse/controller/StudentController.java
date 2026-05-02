package com.Ashhad.studentcourse.controller;

import com.Ashhad.studentcourse.entity.Course;
import com.Ashhad.studentcourse.entity.Student;
import com.Ashhad.studentcourse.service.CourseService;
import com.Ashhad.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    // ========== LIST ALL STUDENTS ==========
    @GetMapping
    public String listStudents(Model model) {
        List<Student> students = studentService.getAllStudents();
        List<Student> enrolledStudents = studentService.getStudentsEnrolledInAnyCourse();
        model.addAttribute("students", students);
        model.addAttribute("enrolledStudents", enrolledStudents);
        return "students/list";
    }

    // ========== SHOW ADD FORM ==========
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("allCourses", courseService.getAllCourses());
        return "students/add";
    }

    // ========== HANDLE ADD FORM SUBMISSION ==========
    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("student") Student student,
                             BindingResult result,
                             @RequestParam(value = "courseIds", required = false) List<Long> courseIds,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "students/add";
        }
        try {
            if (courseIds != null) {
                for (Long courseId : courseIds) {
                    courseService.getCourseById(courseId)
                            .ifPresent(student.getCourses()::add);
                }
            }
            studentService.saveStudent(student);
            redirectAttributes.addFlashAttribute("successMessage", "Student added successfully!");
            return "redirect:/students";
        } catch (DataIntegrityViolationException e) {
            result.rejectValue("email", "error.student", "A student with this email already exists.");
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "students/add";
        }
    }

    // ========== SHOW EDIT FORM ==========
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            model.addAttribute("student", student.get());
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "students/edit";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Student not found.");
            return "redirect:/students";
        }
    }

    // ========== HANDLE EDIT FORM SUBMISSION ==========
    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult result,
                                @RequestParam(value = "courseIds", required = false) List<Long> courseIds,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "students/edit";
        }
        try {
            student.setId(id);
            student.getCourses().clear();
            if (courseIds != null) {
                for (Long courseId : courseIds) {
                    courseService.getCourseById(courseId)
                            .ifPresent(student.getCourses()::add);
                }
            }
            studentService.saveStudent(student);
            redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");
            return "redirect:/students";
        } catch (DataIntegrityViolationException e) {
            result.rejectValue("email", "error.student", "A student with this email already exists.");
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "students/edit";
        }
    }
}