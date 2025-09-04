package com.example.demo.student.service;

import com.example.demo.student.pojo.User;
import com.example.demo.student.pojo.dto.UserDto;

public interface IUserService {
    /**
     * 插入用户
     * @param userDto
     */
    User addUser(UserDto userDto);
}
