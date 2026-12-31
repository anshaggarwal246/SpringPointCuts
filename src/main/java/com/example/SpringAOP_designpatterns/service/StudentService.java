package com.example.SpringAOP_designpatterns.service;

import com.example.SpringAOP_designpatterns.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public Student createStudent(Student student, String temp){
        System.out.println("student saved + data received -> " + temp);

        return student;
//        throw new RuntimeException("error occured");
    }

    public String getStudent(String s){
//        String s = "all data";
        System.out.println(s);
        return s;
    }
}
