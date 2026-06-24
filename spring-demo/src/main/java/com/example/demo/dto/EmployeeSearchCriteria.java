/**
 * 员工检索条件DTO
 * 支持多字段组合查询
 */
package com.example.demo.dto;

import java.time.LocalDate;

public class EmployeeSearchCriteria {
    private Long empId; // 社員ID
    private String empName; // 社員名
    private String empKana; // 社員名（カナ）
    private Integer ageFrom;
    private Integer ageTo;
    private Long salaryFrom;
    private Long salaryTo;
    private LocalDate joinDateFrom;
    private LocalDate joinDateTo;
    private String grade; // 等級
    private String isResigned; // 退職フラグ
    private String deptCd; // 部署コード
    private String positionCd; // 職位コード

    public EmployeeSearchCriteria() {}

    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public String getEmpKana() { return empKana; }
    public void setEmpKana(String empKana) { this.empKana = empKana; }
    public Integer getAgeFrom() { return ageFrom; }
    public void setAgeFrom(Integer ageFrom) { this.ageFrom = ageFrom; }
    public Integer getAgeTo() { return ageTo; }
    public void setAgeTo(Integer ageTo) { this.ageTo = ageTo; }
    public Long getSalaryFrom() { return salaryFrom; }
    public void setSalaryFrom(Long salaryFrom) { this.salaryFrom = salaryFrom; }
    public Long getSalaryTo() { return salaryTo; }
    public void setSalaryTo(Long salaryTo) { this.salaryTo = salaryTo; }
    public LocalDate getJoinDateFrom() { return joinDateFrom; }
    public void setJoinDateFrom(LocalDate joinDateFrom) { this.joinDateFrom = joinDateFrom; }
    public LocalDate getJoinDateTo() { return joinDateTo; }
    public void setJoinDateTo(LocalDate joinDateTo) { this.joinDateTo = joinDateTo; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getIsResigned() { return isResigned; }
    public void setIsResigned(String isResigned) { this.isResigned = isResigned; }
    public String getDeptCd() { return deptCd; }
    public void setDeptCd(String deptCd) { this.deptCd = deptCd; }
    public String getPositionCd() { return positionCd; }
    public void setPositionCd(String positionCd) { this.positionCd = positionCd; }
}