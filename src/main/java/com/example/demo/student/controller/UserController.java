package com.example.demo.student.controller;

import com.example.demo.student.pojo.ResponseMessage;
import com.example.demo.student.pojo.User;
import com.example.demo.student.pojo.dto.UserDto;
import com.example.demo.student.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController // 将对象转换为json
@RequestMapping ("/user") // 客户端访问当前接口的地址
public class UserController {

    @Autowired
    IUserService userService;

    // 增加
    @PostMapping
    /**
     * @Validated也是来自spring-boot-starter-validation依赖的验证
     *
     * {
     *   "timestamp": "2025-09-04T15:12:24.000+00:00",
     *   "status": 400,
     *   "error": "Bad Request",
     *   "path": "/user"
     * }
     */
    public ResponseMessage<User> postUser(@Validated @RequestBody UserDto userDto){
        User userAddd = userService.addUser(userDto); // 调用service层的数据访问方法
        return ResponseMessage.success(userAddd);
    }

    // 查询
//    @GetMapping

    // 修改
//    @PutMapping

    // 删除
//    @DeleteMapping

}
