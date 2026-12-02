package com.rahul.filterDemo.controllers;

import com.rahul.filterDemo.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController()
@RequestMapping("student/api")
public class StudentController {

    List<Student> studentList = new ArrayList<Student>();

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student){
        Student obj = new Student(student.getId(), student.getName(), student.getEmail());
        studentList.add(obj);
        return student;
    }

    @GetMapping("/getStudents")
    public List<Student> getAllStudents(){
        return studentList;
    }


}
