package com.tatu.employee_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
@Autowired
public EmployeeRepository employeeRepository;

    public List<Employee> getEmployees(){
    return employeeRepository.findAll();
}

    public ResponseEntity<Employee> addEmployee(Employee employee) {
        employeeRepository.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    public ResponseEntity<List<Employee>> addManyEmployees(List<Employee> employees){
        employeeRepository.saveAll(employees);
        return ResponseEntity.status(HttpStatus.CREATED).body(employees);
    }
}
