package com.dailycodebuffer.spring_boot_demo.Error;

public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message){
        super(message);
    }
}