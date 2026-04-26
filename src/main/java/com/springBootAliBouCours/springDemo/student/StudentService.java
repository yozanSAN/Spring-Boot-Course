package com.springBootAliBouCours.springDemo.student;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {
    // CREATING THE STUDENTS LIST
    private final List<Student> allStudents = List.of(
            new Student("sakashimma", "youkoshimma", LocalDate.parse("2003-11-03"), "sakashimmaYOUKO@gmail.com", 22),
            new Student(
                    "Omar",
                    "El Amrani",
                    LocalDate.parse("2002-09-15"),
                    "omar.amrani@gmail.com",
                    23
            ),
            new Student(
                    "ikrame",
                    "El khnifra",
                    LocalDate.parse("2008-09-15"),
                    "omar.amrani@gmail.com",
                    17
            )
    );

    //A FUNCTION OT GET ALL STUDENTS
    public List<Student> getAllStudents() {
        return allStudents;
    }

    // A FUNCTION THAT FILTERS STUDENTS BY AGE(AGE >= 18)
    public List<Student> getStudentByAge() {
        return allStudents.stream()
                .filter(s -> s.getAge() >= 18).toList();
    }

    //A FUNCTION TO COUNT THE STUDENTS
    public int countStudents() {
        return allStudents.size();
    }
}
