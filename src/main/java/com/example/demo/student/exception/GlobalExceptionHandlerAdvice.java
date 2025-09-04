package com.example.demo.student.exception;

import com.example.demo.student.pojo.ResponseMessage;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


/**
 * 统一的异常处理
 */
@RestControllerAdvice
public class GlobalExceptionHandlerAdvice {
    Logger log = LoggerFactory.getLogger(GlobalExceptionHandlerAdvice.class);

    @ExceptionHandler({Exception.class}) // 传递所有的异常 Exception.class
        public ResponseMessage handleExption(Exception e, HttpServletRequest request){
        log.error("统一异常",e);
        return new ResponseMessage();

        }


}
