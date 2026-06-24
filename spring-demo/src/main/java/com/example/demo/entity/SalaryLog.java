/**
 * 薪资变更记录表实体 (SALARY_LOG)
 */
package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "SALARY_LOG")
public class SalaryLog {

    @Id
    @Column(name = "LOG_ID", nullable = false) // ログID
    private Long logId;

    @Column(name = "EMP_ID", nullable = false) // 社員ID
    private Long empId;

    @Column(name = "CHANGE_DATE", nullable = false) // 変更日
    private LocalDate changeDate;

    @Column(name = "OLD_SALARY") // 旧給与
    private Long oldSalary;

    @Column(name = "NEW_SALARY", nullable = false) // 新給与
    private Long newSalary;

    @Column(name = "CHANGE_REASON", length = 50) // 変更理由
    private String changeReason;

    public SalaryLog() {}

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }
    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }
    public LocalDate getChangeDate() { return changeDate; }
    public void setChangeDate(LocalDate changeDate) { this.changeDate = changeDate; }
    public Long getOldSalary() { return oldSalary; }
    public void setOldSalary(Long oldSalary) { this.oldSalary = oldSalary; }
    public Long getNewSalary() { return newSalary; }
    public void setNewSalary(Long newSalary) { this.newSalary = newSalary; }
    public String getChangeReason() { return changeReason; }
    public void setChangeReason(String changeReason) { this.changeReason = changeReason; }
}
