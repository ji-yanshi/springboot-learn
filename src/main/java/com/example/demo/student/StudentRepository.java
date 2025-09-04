package com.example.demo.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository // 用来标注这是一个 数据访问对象（Data Access Object, DAO）
public interface StudentRepository extends JpaRepository<Student, Long> { //CrudRepository这个泛型包含两种类型 一是要操作的类的类型 二是这个类在数据库中主键的类型
    // select * from student where email = ?
    @Query("SELECT s FROM Student s WHERE s.email =?1")
    Optional<Student> findStudentByEmail(String e);
}
