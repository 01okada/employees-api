package com.github._okada.employees.controller;

import com.github._okada.employees.entity.Employee;
import com.github._okada.employees.request.EmployeeRequest;
import com.github._okada.employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("{/api/employees}")
@Tag(name ="Employee REST API endpoint")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService){
        employeeService = theEmployeeService;
    }


    @Operation(summary = "Get all employees")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @Operation(summary = "Get single employee")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{employeeId}")
    public Employee getEmployee(@PathVariable @Min(value=1) long employeeId){
        Employee theEmployee = employeeService.findById(employeeId);
        return theEmployee;
    }

    @Operation(summary= "Create a new employee to the db")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee addEmployee(@Valid @RequestBody EmployeeRequest theEmployee){
        Employee dbEmployee = employeeService.save(theEmployee);
            return dbEmployee;
    }

    @Operation(summary = "Update an employee")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping
    public Employee updateEmployee(@PathVariable @Min(value = 1) long employeeId, @Valid @RequestBody EmployeeRequest employeeRequest){
        Employee dbEmployee = employeeService.update(employeeId, employeeRequest);
        return dbEmployee;
    }

    @Operation(summary ="Delete an employee")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping({"employeeId"})
   public void deleteEmployee(@PathVariable @Min(value =1) long employeeId){
        employeeService.deleteById(employeeId);
   }

}
