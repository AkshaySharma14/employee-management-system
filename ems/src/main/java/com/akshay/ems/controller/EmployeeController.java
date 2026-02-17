package com.akshay.ems.controller;

import com.akshay.ems.entity.Employee;
import com.akshay.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    //get by id
    @GetMapping("/id/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }

    //Get All Employee
    @GetMapping("/all")
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployee();
    }

    //Add Employee
    @PostMapping
    public String addEmployee(@RequestBody Employee employee){
        employeeService.addEmployee(employee);
        return "Employee added successfully..";
    }

    //delete employee by id
    @DeleteMapping("/delete/{id}")
    public String deleteEmployeeById(@PathVariable Long id){
        employeeService.deleteEmployeeById(id);
        return "Deleted sucessfully!!";
    }

    //update employee by id
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable Long id,@RequestBody Employee employee){
        employeeService.updateEmployee(id, employee);
        return "Updated sucessfully!!";
    }

}
