/**
 * 员工检索条件构建器
 * 使用JPA Criteria API动态构建查询条件
 */
package com.example.demo.entity;

import com.example.demo.dto.EmployeeSearchCriteria;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeSpecification {

    public static Specification<Employee> withSearchCriteria(EmployeeSearchCriteria criteria) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getEmpId() != null) {
                predicates.add(cb.equal(root.get("empId"), criteria.getEmpId()));
            }

            if (criteria.getEmpName() != null && !criteria.getEmpName().trim().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("empName")),
                        "%" + criteria.getEmpName().trim().toLowerCase() + "%"));
            }

            if (criteria.getEmpKana() != null && !criteria.getEmpKana().trim().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("empKana")),
                        "%" + criteria.getEmpKana().trim().toLowerCase() + "%"));
            }

            if (criteria.getAgeFrom() != null && criteria.getAgeTo() != null) {
                LocalDate from = LocalDate.now().minusYears(criteria.getAgeFrom());
                LocalDate to = LocalDate.now().minusYears(criteria.getAgeTo());
                predicates.add(cb.between(root.get("birthDate"), to, from));
            } else if (criteria.getAgeFrom() != null) {
                LocalDate start = LocalDate.now().minusYears(criteria.getAgeFrom() + 1).plusDays(1);
                LocalDate end = LocalDate.now().minusYears(criteria.getAgeFrom());
                predicates.add(cb.between(root.get("birthDate"), start, end));
            } else if (criteria.getAgeTo() != null) {
                LocalDate start = LocalDate.now().minusYears(criteria.getAgeTo() + 1).plusDays(1);
                LocalDate end = LocalDate.now().minusYears(criteria.getAgeTo());
                predicates.add(cb.between(root.get("birthDate"), start, end));
            }

            if (criteria.getSalaryFrom() != null && criteria.getSalaryTo() != null) {
                predicates.add(cb.between(root.get("salaryMonthly"), criteria.getSalaryFrom(), criteria.getSalaryTo()));
            } else if (criteria.getSalaryFrom() != null) {
                predicates.add(cb.equal(root.get("salaryMonthly"), criteria.getSalaryFrom()));
            } else if (criteria.getSalaryTo() != null) {
                predicates.add(cb.equal(root.get("salaryMonthly"), criteria.getSalaryTo()));
            }

            if (criteria.getJoinDateFrom() != null && criteria.getJoinDateTo() != null) {
                predicates.add(cb.between(root.get("joinDate"), criteria.getJoinDateFrom(), criteria.getJoinDateTo()));
            } else if (criteria.getJoinDateFrom() != null) {
                predicates.add(cb.equal(root.get("joinDate"), criteria.getJoinDateFrom()));
            } else if (criteria.getJoinDateTo() != null) {
                predicates.add(cb.equal(root.get("joinDate"), criteria.getJoinDateTo()));
            }

            if (criteria.getGrade() != null && !criteria.getGrade().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("grade"), criteria.getGrade().trim()));
            }

            if (criteria.getIsResigned() != null && !criteria.getIsResigned().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("isResigned"), criteria.getIsResigned().trim()));
            }

            if (criteria.getDeptCd() != null && !criteria.getDeptCd().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("deptCd"), criteria.getDeptCd().trim()));
            }

            if (criteria.getPositionCd() != null && !criteria.getPositionCd().trim().isEmpty()) {
                predicates.add(cb.equal(root.get("positionCd"), criteria.getPositionCd().trim()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}