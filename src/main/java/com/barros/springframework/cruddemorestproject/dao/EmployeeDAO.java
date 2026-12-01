package com.barros.springframework.cruddemorestproject.dao;

import com.barros.springframework.cruddemorestproject.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    List<Employee> findAll();
    Employee getEmployee(int id);
    Employee save(Employee theEmployee);
    void deleteById(int id);
}
