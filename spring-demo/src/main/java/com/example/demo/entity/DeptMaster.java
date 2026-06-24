/**
 * 部门主表实体 (DEPT_MASTER)
 */
package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "DEPT_MASTER")
public class DeptMaster {

    @Id
    @Column(name = "DEPT_CD", length = 4, nullable = false) // 部署コード
    private String deptCd;

    @Column(name = "DEPT_NAME", length = 30, nullable = false) // 部署名称
    private String deptName;

    @Column(name = "PARENT_DEPT_CD", length = 4) // 親部署コード
    private String parentDeptCd;

    @Column(name = "MANAGER_ID") // マネージャーID
    private Long managerId;

    @Column(name = "ESTABLISH_DATE", nullable = false) // 設立日
    private LocalDate establishDate;

    @Column(name = "FLOOR_NO") // フロア番号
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
