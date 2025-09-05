package com.example.demo.student.pojo;

import lombok.Data;
import org.springframework.http.HttpStatus;
@Data
public class ResponseMessage<T> {
    private int code;
    private String message;
    private T data;

    public ResponseMessage(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static<T> ResponseMessage<T> success(T data){
        return new ResponseMessage(HttpStatus.OK.value(),"success!",data);
    }

    public static<T> ResponseMessage<T> error(String message){
        return new ResponseMessage(HttpStatus.NOT_FOUND.value(), message, null);
    }
}