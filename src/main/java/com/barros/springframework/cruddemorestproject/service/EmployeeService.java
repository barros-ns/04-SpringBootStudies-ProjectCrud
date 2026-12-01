package com.barros.springframework.cruddemorestproject.service;

import com.barros.springframework.cruddemorestproject.entity.Employee;

import java.util.List;


public interface EmployeeService {
    List<Employee> findAll();
    Employee getEmployee(int id);
    Employee save(Employee theEmployee);
    void deleteById(int id);
}
