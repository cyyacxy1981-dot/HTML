/**
 * 请假记录表实体 (LEAVE_RECORD)
 */
package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "LEAVE_RECORD")
public class LeaveRecord {

    @Id
    @Column(name = "LEAVE_ID", nullable = false) // 休暇ID
    private Long leaveId;

    @Column(name = "EMP_ID", nullable = false) // 社員ID
    private Long empId;

    @Column(name = "LEAVE_TYPE", length = 2, nullable = false) // 休暇種別
    private String leaveType;

    @Column(name = "START_DATE", nullable = false) // 開始日
    private LocalDate startDate;

    @Column(name = "END_DATE", nullable = false) // 終了日
    private LocalDate endDate;

    @Column(name = "DAYS_COUNT", nullable = false) // 日数
    private Long daysCount;

    @Column(name = "REASON", length = 100) // 理由
    private String reason;

    @Column(name = "IS_APPROVED", length = 1) // 承認フラグ
    private String isApproved;

    public LeaveRecord() {}

    public Long getLeaveId() { return leaveId; }
    public void setLeaveId(Long leaveId) { this.leaveId = leaveId; }
    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }
    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Long getDaysCount() { return daysCount; }
    public void setDaysCount(Long daysCount) { this.daysCount = daysCount; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getIsApproved() { return isApproved; }
    public void setIsApproved(String isApproved) { this.isApproved = isApproved; }
}
