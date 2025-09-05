package com.example.demo.student.service;

import com.example.demo.student.pojo.StudentDtoEntity;
import com.example.demo.student.pojo.StudentEntity;
import com.example.demo.student.repository.StudentRepository;
import org.hibernate.annotations.DialectOverride;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService implements IStudentService{
@Autowired
    StudentRepository studentRepository;
    @Override
    public StudentEntity add(StudentDtoEntity addDtoEntity){
        // CrudRepository.save() 需要接收 JPA 实体类，
        // 这里传入的是 DTO，所以需要先转换为 StudentEntity 再保存
        // 1 转换
        StudentEntity studentPojo = new StudentEntity();
        BeanUtils.copyProperties(addDtoEntity,studentPojo);
        // 2 传入
        return studentRepository.save(studentPojo);
    }

    // 新增 get 方法
    @Override
    public Optional<StudentEntity> get(Integer id) {
        return studentRepository.findById(id);
    }

    @Override
    public void delete(Integer id){
        studentRepository.deleteById(id);
    }



}
