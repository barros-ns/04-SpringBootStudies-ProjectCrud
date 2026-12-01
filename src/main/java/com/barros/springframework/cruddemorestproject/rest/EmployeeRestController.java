package com.barros.springframework.cruddemorestproject.rest;

import com.barros.springframework.cruddemorestproject.dao.EmployeeDAO;
import com.barros.springframework.cruddemorestproject.entity.Employee;
import com.barros.springframework.cruddemorestproject.service.EmployeeService;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.HTML;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    //inject employee dao
    private EmployeeService employeeService;

    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //expose "/employees" and return a list of employees
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){

        Employee employee = employeeService.getEmployee(employeeId);

        if(employee == null){
            throw new RuntimeException("Employee not found - " + employeeId);
        }
        return employee;
    }
    //Add Mapping for Post /employees - add new employees

    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee employee){
        employee.setId(0);
        Employee savedEmployee = employeeService.save(employee);

        return savedEmployee;
    }

    //add mapping for PUT /employees
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee){
        return employeeService.save(employee);
    }
}
