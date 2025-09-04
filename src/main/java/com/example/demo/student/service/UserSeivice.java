package com.example.demo.student.service;

import com.example.demo.student.pojo.User;
import com.example.demo.student.pojo.dto.UserDto;
import com.example.demo.student.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserSeivice implements IUserService {
    @Autowired
    UserRepository userRepository;

    @Override
    public User addUser(UserDto userDto) {
        // 调用repository层的数据访问方法

        User userPojo = new User();
        // 转换类型
        BeanUtils.copyProperties(userDto, userPojo);

        return userRepository.save(userPojo);
    }
}