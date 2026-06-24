package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "DEPT_MASTER")
public class DeptMaster {

    @Id
    @Column(name = "DEPT_CD", length = 4, nullable = false)
    private String deptCd;

    @Column(name = "DEPT_NAME", length = 30, nullable = false)
    private String deptName;

    @Column(name = "PARENT_DEPT_CD", length = 4)
    private String parentDeptCd;

    @Column(name = "MANAGER_ID")
    private Long managerId;

    @Column(name = "ESTABLISH_DATE", nullable = false)
    private LocalDate establishDate;

    @Column(name = "FLOOR_NO")
    private Long floorNo;

    public DeptMaster() {}

    public String getDeptCd() { return deptCd; }
    public void setDeptCd(String deptCd) { this.deptCd = deptCd; }
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public String getParentDeptCd() { return parentDeptCd; }
    public void setParentDeptCd(String parentDeptCd) { this.parentDeptCd = parentDeptCd; }
    public Long getManagerId() { return managerId; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }
    public LocalDate getEstablishDate() { return establishDate; }
    public void setEstablishDate(LocalDate establishDate) { this.establishDate = establishDate; }
    public Long getFloorNo() { return floorNo; }
    public void setFloorNo(Long floorNo) { this.floorNo = floorNo; }
}
