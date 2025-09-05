package com.example.demo.student.pojo;

/**
 * Dto类
 * 避免直接把数据库实体（Entity）暴露给外部，减少风险
 * DTO 和数据库实体分开，可以灵活修改传输的数据结构，而不会影响数据库设计。
 */
public class StudentDtoEntity {
    private Integer userId;
    private String userName;
    private String userEmail;
    private String userPassword;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    @Override
    public String toString() {
        return "StudentDtoEntity{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", userPassword='" + userPassword + '\'' +
                '}';
    }
}