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
    public Employee updateEmployee(Long id, Employee employee){
        Employee existingEmployee = employeeRepo.findById(id).orElse(null);

        if(existingEmployee == null){
            return null; // or throw exception
        }

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setPhoneNumber(employee.getPhoneNumber());
        existingEmployee.setDob(employee.getDob());

        return employeeRepo.save(existingEmployee);
    }


    //delete employee by id
    public void deleteEmployeeById(Long id){
        employeeRepo.deleteById(id);
    }
}
