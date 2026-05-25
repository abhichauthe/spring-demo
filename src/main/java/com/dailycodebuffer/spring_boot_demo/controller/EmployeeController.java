package com.dailycodebuffer.spring_boot_demo.controller;

import com.dailycodebuffer.spring_boot_demo.model.Employee;
import com.dailycodebuffer.spring_boot_demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public Employee save(@RequestBody Employee employee){
        return employeeService.save(employee);

    }

    @GetMapping
    public List<Employee> getALLEmployees(){
        return employeeService.getAllEmployess();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable  String id){
    return employeeService.getEmployeeById(id);

    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeById(@PathVariable String id){
        return employeeService.deleteEmployeeId(id);
    }
}
