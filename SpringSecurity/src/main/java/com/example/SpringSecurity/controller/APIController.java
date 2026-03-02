package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class APIController {
    List<Student> students= new ArrayList<Student>(Arrays.asList(
            new Student(1,"Sowmya","CSE"),
            new Student(2,"Sounder","Civil")
    ));

    @GetMapping("/students")
    public List<Student> getStudents()
    {
        return students;
    }
    @PostMapping("/addStudent")
    public String addStudent(@RequestBody Student student)
    {
        students.add(student);
        return "Student added";
    }
    @GetMapping("/csrf-token")
    public CsrfToken getToken(HttpServletRequest request)
    {
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
