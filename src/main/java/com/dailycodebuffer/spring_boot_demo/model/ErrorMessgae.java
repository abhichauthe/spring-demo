package com.dailycodebuffer.spring_boot_demo.model;

import org.springframework.http.HttpStatus;

public class ErrorMessgae {
    private HttpStatus status;
    private String message;

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ErrorMessgae() {
    }

    public ErrorMessgae(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }
}
