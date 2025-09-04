package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository) { //CommandLineRunner是一个接口 用在springboot启动后 立即执行一段逻辑
        return args -> {
            // 实例化两个学生
            Student mary = new Student("chenjunjie", "zmiss@myyahoo.com", LocalDate.of(2023,2,23));
            Student bob = new Student("junjie", "zmiss@163.com", LocalDate.of(1923,2,23));
            // 将两个学生保存到数据库
            // 使用了studentRepository的函数 和 List的函数
            studentRepository.saveAll(
                    List.of(mary, bob)
            );
        };
    }
}
