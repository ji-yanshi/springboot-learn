package com.example.demo.student.pojo;

import org.springframework.http.HttpStatus;

/**
 * 此文件是用于给前端返回标准码的 防止返回一堆乱七八糟数据 前端不好处理
 *
 */

public class ResponseMessage<T> {
    private Integer code; // 200 500 404
    private String message;
    private T user; // 使用泛型
    private T data;


    // controller层每次都要new就很麻烦 这里封装成一个ResponseMessage类型的函数
    // 成功调用这个方法
    public static <T> ResponseMessage<T> success(T data){
        ResponseMessage response = new ResponseMessage(); // 学习的时候 这种语句不用在意 因为你要使用一个类的方法 你就得实例化

        response.setCode(HttpStatus.OK.value());
        response.setMessage("success!");
        response.setData(data);
        /**
         *  这里返回response response有code message user data这些字段 所以请求获取到类似下面这样是没问题的
         *  {
         *   "code": 200,
         *   "message": "success!",
         *   "user": null,
         *   "data": {
         *     "password": "654321",
         *     "email": "lisi@example.com",
         *     "userName": null,
         *     "userID": 152
         *   }
         */
        return response;

    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getUser() {
        return user;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    @Override
    public String toString() {
        return "ResponseMessage{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", user=" + user +
                ", data=" + data +
                '}';
    }
}