package com.github._okada.employees.service;

import com.github._okada.employees.entity.Employee;
import com.github._okada.employees.request.EmployeeRequest;
import jakarta.transaction.Transactional;

import java.util.List;


public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(long theId);

    Employee save(EmployeeRequest theEmployeeRequest);

    Employee update(long id, EmployeeRequest employeeRequest);

    Employee convertToEmployee(long id, EmployeeRequest employeeRequest );

    void deleteById(long theId);


}

