package com.github._okada.employees.dao;

import com.github._okada.employees.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    List<Employee> findAll();
}
