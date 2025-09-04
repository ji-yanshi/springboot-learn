package com.example.demo.student.pojo.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.antlr.v4.runtime.misc.NotNull;

public class UserDto{

    /**
     * 参数类型验证
     */

    /**
     * 下面的注解来自于依赖
     * <dependency>
     *   <groupId>org.springframework.boot</groupId>
     *   <artifactId>spring-boot-starter-validation</artifactId>
     * </dependency>
     * 用于检查参数
     */
    @NotBlank(message = "用户名不可为空!")
    private String userName;
    @NotBlank(message = "密码不可为空!")
    private String password;
    @Email(message = "格式有误!")
    private String email;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
