package com.example.SpringAOP_designpatterns.controller;

import com.example.SpringAOP_designpatterns.dto.Student;
import com.example.SpringAOP_designpatterns.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student s = studentService.createStudent(student, "temp data");
        return ResponseEntity.ok(s);
    }

    @GetMapping
    public ResponseEntity<String> getStudent(){
        String s = studentService.getStudent("hi");
        return ResponseEntity.ok(s);
    }
}
