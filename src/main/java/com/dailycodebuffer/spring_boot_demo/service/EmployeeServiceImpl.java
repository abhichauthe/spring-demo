package com.dailycodebuffer.spring_boot_demo.service;

import com.dailycodebuffer.spring_boot_demo.Error.EmployeeNotFoundException;
import com.dailycodebuffer.spring_boot_demo.model.Employee;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    List<Employee> employees = new ArrayList<>();

    @Override
    public Employee save(Employee employee) {

        if(employee.getEmployeeId() == null || employee.getEmailId().isEmpty()){
            employee.setEmployeeId(UUID.randomUUID().toString());
        }

        employees.add(employee);

        return employee;


        }

    @Override
    public List<Employee> getAllEmployess() {
        return employees;
    }

    @Override
    public Employee getEmployeeById(String id) {
        return employees
                .stream()
                .filter(employee -> employee.getEmployeeId().equalsIgnoreCase(id))
                .findFirst().orElseThrow(() -> new EmployeeNotFoundException(" " + "Employee Not found id :" + id));


    }

    @Override
    public String deleteEmployeeId(String id) {
        Employee employee =
                            employees.stream().filter(e -> e.getEmployeeId().equalsIgnoreCase(id)).findFirst().get();

        employees.remove(employee);
        return "Employee deleted with the id" + id;
    }

}