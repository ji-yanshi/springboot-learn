package com.example.demo.student.controller;

import com.example.demo.student.pojo.ResponseMessage;
import com.example.demo.student.pojo.StudentDtoEntity;
import com.example.demo.student.pojo.StudentEntity;
import com.example.demo.student.service.IStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController // 对象 to json
@RequestMapping("/user")
public class StudentController {

    @Autowired
    IStudentService studentService;
    // 增加数据
    @PostMapping
    // @RequestBody  json to 对象
    public ResponseMessage addStudent(@RequestBody StudentDtoEntity studentDto) {
        StudentEntity newEntity = new StudentEntity();
        newEntity = studentService.add(studentDto);

        return ResponseMessage.success(newEntity);
    }


    @GetMapping("/{id}")
    public ResponseMessage getStudent(@PathVariable int id){
        Optional<StudentEntity> studentOpt = studentService.get(id);
        if (studentOpt.isPresent()) {
            return ResponseMessage.success(studentOpt.get());
        } else {
            return ResponseMessage.error("用户不存在");
        }
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id){
        studentService.delete(id);
    }

}
