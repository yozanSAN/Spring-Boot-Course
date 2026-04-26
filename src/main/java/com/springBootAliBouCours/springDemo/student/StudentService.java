package com.springBootAliBouCours.springDemo.student;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {
    public List<Student> getAllStudents() {
        return List.of(
                new Student("sakashimma", "youkoshimma", LocalDate.parse("2003-11-03"), "sakashimmaYOUKO@gmail.com", 22),
                new Student(
                        "Omar",
                        "El Amrani",
                        LocalDate.parse("2002-09-15"),
                        "omar.amrani@gmail.com",
                        23
                )
        );
    }
}
