package com.barros.springframework.cruddemorestproject.dao;

import com.barros.springframework.cruddemorestproject.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "members")
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

    //that's it!!
}
