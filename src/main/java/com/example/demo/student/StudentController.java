package com.example.demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService example;
    @Autowired
    public StudentController(StudentService example) {
        this.example = example;
    }

    @GetMapping //get的映射 所以访问8080端口能够拿到数据
    public List<Student> getStudents() {
        return example.getStudents();
    }
   @PostMapping("/api/student")
    public void registerNewStudent(@RequestBody Student student) {
        example.addNewStudent(student);
    }
    @DeleteMapping(path = "{studentID}")
    public void deleteStudent(@PathVariable("studentID") Long id) {
        example.deleteStudent(id);
    }
}
