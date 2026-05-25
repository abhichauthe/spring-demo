package com.dailycodebuffer.spring_boot_demo.service;

import com.dailycodebuffer.spring_boot_demo.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee save(Employee employee);

    List<Employee> getAllEmployess();

    Employee getEmployeeById(String id);

    String deleteEmployeeId(String id);
}
