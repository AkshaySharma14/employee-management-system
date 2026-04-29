package com.akshay.ems.controller;

import com.akshay.ems.entity.Employee;
import com.akshay.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController
{

    @Autowired
    private EmployeeService employeeService;


    //get by id
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id)
    {
        Employee employee = employeeService.getEmployeeById(id);

        if (employee == null)
        {
            return ResponseEntity.notFound().build();
        }
            return ResponseEntity.ok(employee);
    }


    //Get All Employee
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee()
    {
        List<Employee> employees =  employeeService.getAllEmployee();
        return ResponseEntity.ok(employees);
    }


    //Add Employee
    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee)
    {
        Employee savedEmployee =  employeeService.addEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedEmployee);
    }

    //delete employee by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id)
    {
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.noContent().build();
    }

    //update employee by id
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee)
    {
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);

        if(updatedEmployee == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedEmployee);
    }

}
