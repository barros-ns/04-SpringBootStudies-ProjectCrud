package com.barros.springframework.cruddemorestproject.dao;

import com.barros.springframework.cruddemorestproject.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

    //that's it!!
}
