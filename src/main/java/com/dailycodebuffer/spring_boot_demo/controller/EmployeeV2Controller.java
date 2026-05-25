package com.dailycodebuffer.spring_boot_demo.controller;

import com.dailycodebuffer.spring_boot_demo.model.Employee;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2/employees")
public class EmployeeV2Controller {

    @PostMapping
    public Employee save(@RequestBody Employee employee){
        return employee;

    }
}
