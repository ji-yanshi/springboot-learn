package com.example.demo.student.repository;

import com.example.demo.student.pojo.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User,Integer>{  //<操作的实体类,自增的数据类型>


}
