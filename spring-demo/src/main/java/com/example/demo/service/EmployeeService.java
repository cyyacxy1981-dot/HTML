/**
 * 従業告管理サービス
 * BaseServiceを承纙 + 多条件検索クエリ
 */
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

    /**
     * 条件検索
     */
        public List<Employee> search(EmployeeSearchCriteria criteria) {
        return employeeRepository.findAll(EmployeeSpecification.withSearchCriteria(criteria));
    }
}
