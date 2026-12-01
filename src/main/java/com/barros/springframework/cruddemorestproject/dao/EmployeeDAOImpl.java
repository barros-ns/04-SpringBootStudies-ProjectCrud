package com.barros.springframework.cruddemorestproject.dao;

import com.barros.springframework.cruddemorestproject.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO{
    //Define field for entityManager
    private EntityManager entityManager;

    //Set constructior injection

    @Autowired
    public EmployeeDAOImpl(EntityManager theEntityManager){
        entityManager = theEntityManager;
    }

    @Override
    public List<Employee> findAll() {
        //Create query
        TypedQuery<Employee> theQuery = entityManager.createQuery("from Employee", Employee.class);

        //Execute
        List<Employee> employees = theQuery.getResultList();
        //Return

        return employees;
    }

    @Override
    public Employee getEmployee(int id) {
        return entityManager.find(Employee.class, id);
    }

    @Override
    public Employee save(Employee theEmployee) {
        //save employee
        Employee dbEmployee = entityManager.merge(theEmployee);
        //return the dbEmployee
        return dbEmployee;
    }

    @Override
    public void deleteById(int id) {
        //find employee by id
        Employee employee = entityManager.find(Employee.class, id);

        //remove employee
        entityManager.remove(employee);
    }
}
