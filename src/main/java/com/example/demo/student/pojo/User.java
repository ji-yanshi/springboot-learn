package com.example.demo.student.pojo;

import jakarta.persistence.*;

@Entity //标记为实体类
@Table(name = "tb_user") //指定数据库表名
public class User {
    @Id
    @GeneratedValue // 让Id自动生成
    @Column(name = "user_id")
    private Integer UserID;
    @Column(name = "user_name")
    private String UserName;
    @Column(name = "user_passwd")
    private String password;
    @Column(name = "user_email")
    private String email;

    /**
     *  下面的方法在Windows上使用的是alt+insert快捷键生成的
     */

    public Integer getUserID() {
        return UserID;
    }

    public void setUserID(Integer userID) {
        UserID = userID;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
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
        return "User{" +
                "UserID=" + UserID +
                ", UserName='" + UserName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
