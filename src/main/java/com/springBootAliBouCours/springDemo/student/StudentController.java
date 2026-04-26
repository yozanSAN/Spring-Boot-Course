package com.springBootAliBouCours.springDemo.student;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    //CREATING THE OBJECT(studentService) FROM THE CLASS(StudentService)
    private final StudentService studentService;

    //CONSTRUCTOR FOR THE StudentController CLASS
    StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //ENDPOINT TO GET ALL STUDENTS
    @GetMapping
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    //ENDPOINT TO GET STUDENTS WITH AGE => 18
    @GetMapping("/majors")
    public List<Student> getStudentByAge() {
        return studentService.getStudentByAge();
    }

    //ENDPOINT TO GET THE TOTAL OF STUDENTS
    @GetMapping("/totalStudents")
    public String totalStudents() {
        int count = studentService.countStudents();
        return "Total students: " + count;
    }
}
