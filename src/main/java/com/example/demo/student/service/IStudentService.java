package com.example.demo.student.service;

import com.example.demo.student.pojo.StudentDtoEntity;
import com.example.demo.student.pojo.StudentEntity;

import java.util.Optional;

public interface IStudentService {
    public StudentEntity add(StudentDtoEntity addDtoEntity);
    public Optional<StudentEntity> get(Integer id);
    public void delete(Integer id);

}
