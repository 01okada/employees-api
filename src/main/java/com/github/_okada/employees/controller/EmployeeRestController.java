package com.github._okada.employees.controller;


import com.github._okada.employees.dao.EmployeeDAO;
import com.github._okada.employees.entity.Employee;
import com.github._okada.employees.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService){
        employeeService = theEmployeeService;
    }

    @GetMapping()
    public List<Employee> findAll(){
        return employeeService.findAll();
    }
}
