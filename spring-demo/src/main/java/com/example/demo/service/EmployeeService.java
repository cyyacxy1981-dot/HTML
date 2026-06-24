package com.example.demo.service;

import com.example.demo.dto.EmployeeSearchCriteria;
import com.example.demo.entity.Employee;
import com.example.demo.entity.EmployeeSpecification;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService extends BaseService<Employee, Long> {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository repo) {
        super(repo);
        this.employeeRepository = repo;
    }

    public List<Employee> search(EmployeeSearchCriteria criteria) {
        return employeeRepository.findAll(EmployeeSpecification.withSearchCriteria(criteria));
    }
}
