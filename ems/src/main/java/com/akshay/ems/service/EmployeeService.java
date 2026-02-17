package com.akshay.ems.service;

import com.akshay.ems.entity.Employee;
import com.akshay.ems.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    //add Employee
    public Employee addEmployee(Employee employee){
        return employeeRepo.save(employee);
    }

    //Read Employee by id
    public Employee getEmployeeById(Long id){
        return employeeRepo.findById(id).orElse(null);
    }
    //Read All Employee
    public List<Employee> getAllEmployee(){
        return employeeRepo.findAll();
    }

    //Update employee by id
    public Employee updateEmployee(Long id,Employee employee){
        Employee employee1 = employeeRepo.findById(id).orElse(null);

        if(employee1 != null){
        employee1.setName(employee.getName());
        employee1.setEmail(employee.getEmail());
        employee1.setDepartment(employee.getDepartment());
        employee1.setPhoneNumber(employee.getPhoneNumber());
        employee1.setDob(employee.getDob());
        }
        return employeeRepo.save(employee1);
    }

    //delete employee by id
    public void deleteEmployeeById(Long id){
        employeeRepo.deleteById(id);
    }
}
