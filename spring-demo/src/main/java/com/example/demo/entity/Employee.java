package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @Column(name = "EMP_ID", nullable = false)
    private Long empId;

    @Column(name = "EMP_NAME", length = 20, nullable = false)
    private String empName;

    @Column(name = "EMP_KANA", length = 30, nullable = false)
    private String empKana;

    @Column(name = "GENDER", length = 1, nullable = false)
    private String gender;

    @Column(name = "BIRTH_DATE", nullable = false)
    private LocalDate birthDate;

    @Column(name = "JOIN_DATE", nullable = false)
    private LocalDate joinDate;

    @Column(name = "DEPT_CD", length = 4, nullable = false)
    private String deptCd;

    @Column(name = "POSITION_CD", length = 3, nullable = false)
    private String positionCd;

    @Column(name = "EDUCATION", length = 10, nullable = false)
    private String education;

    @Column(name = "SALARY_MONTHLY", nullable = false)
    private Long salaryMonthly;

    @Column(name = "GRADE", length = 1, nullable = false)
    private String grade;

    @Column(name = "EMAIL", length = 50)
    private String email;

    @Column(name = "PHONE", length = 13)
    private String phone;

    @Column(name = "IS_RESIGNED", length = 1)
    private String isResigned;

    public Employee() {}

    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public String getEmpKana() { return empKana; }
    public void setEmpKana(String empKana) { this.empKana = empKana; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
    public String getDeptCd() { return deptCd; }
    public void setDeptCd(String deptCd) { this.deptCd = deptCd; }
    public String getPositionCd() { return positionCd; }
    public void setPositionCd(String positionCd) { this.positionCd = positionCd; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public Long getSalaryMonthly() { return salaryMonthly; }
    public void setSalaryMonthly(Long salaryMonthly) { this.salaryMonthly = salaryMonthly; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getIsResigned() { return isResigned; }
    public void setIsResigned(String isResigned) { this.isResigned = isResigned; }
}
