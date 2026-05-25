package com.dailycodebuffer.spring_boot_demo.Error;

import com.dailycodebuffer.spring_boot_demo.model.ErrorMessgae;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@RestControllerAdvice
public class RestResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorMessgae employeeNotFoundHandler(EmployeeNotFoundException exception){
        ErrorMessgae message = new ErrorMessgae(HttpStatus.NOT_FOUND,exception.getMessage());
        return message;
    }

    @ExceptionHandler(Exception.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorMessgae genericExceptionHandler(Exception exception){
        ErrorMessgae message = new ErrorMessgae(HttpStatus.INTERNAL_SERVER_ERROR,exception.getMessage());
        return message;
    }
}
