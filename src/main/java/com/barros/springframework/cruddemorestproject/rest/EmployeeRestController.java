package com.barros.springframework.cruddemorestproject.rest;

import com.barros.springframework.cruddemorestproject.dao.EmployeeDAO;
import com.barros.springframework.cruddemorestproject.entity.Employee;
import com.barros.springframework.cruddemorestproject.service.EmployeeService;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import javax.swing.text.html.HTML;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    //inject employee dao
    private EmployeeService employeeService;
    private JsonMapper jsonMapper;

    public EmployeeRestController(EmployeeService employeeService, JsonMapper jsonMapper) {
        this.employeeService = employeeService;
        this.jsonMapper = jsonMapper;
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

    //add mapping for PATCH
    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId,
                                  @RequestBody Map<String, Object> patchPayload){
        Employee tempEmployee = employeeService.getEmployee(employeeId);

        //throw exception if null
        if(tempEmployee == null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        //throw exception if request body contains id key
        if(patchPayload.containsKey("id")){
            throw new RuntimeException("Employee id not allowed in request body - " + employeeId);
        }

        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee,patchPayload);

        Employee dbEmployee = employeeService.save(patchedEmployee);

        return dbEmployee;
    }

    //Add mapping for DELETE

    @DeleteMapping("/employees/{employeeId}")
    public String deleteId(@PathVariable int employeeId){
        Employee tempEmployee = employeeService.getEmployee(employeeId);

        if(tempEmployee == null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }
        
        employeeService.deleteById(employeeId);

        return "Deleted employee id - " + employeeId;
    }
}
