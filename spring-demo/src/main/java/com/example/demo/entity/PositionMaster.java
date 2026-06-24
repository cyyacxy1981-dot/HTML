package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "POSITION_MASTER")
public class PositionMaster {

    @Id
    @Column(name = "POSITION_CD", length = 3, nullable = false)
    private String positionCd;

    @Column(name = "POSITION_NAME", length = 20, nullable = false)
    private String positionName;

    @Column(name = "RANK_LEVEL", nullable = false)
    private Long rankLevel;

    @Column(name = "BASE_SALARY_MIN", nullable = false)
    private Long baseSalaryMin;

    @Column(name = "BASE_SALARY_MAX", nullable = false)
    private Long baseSalaryMax;

    public PositionMaster() {}

    public String getPositionCd() { return positionCd; }
    public void setPositionCd(String positionCd) { this.positionCd = positionCd; }
    public String getPositionName() { return positionName; }
    public void setPositionName(String positionName) { this.positionName = positionName; }
    public Long getRankLevel() { return rankLevel; }
    public void setRankLevel(Long rankLevel) { this.rankLevel = rankLevel; }
    public Long getBaseSalaryMin() { return baseSalaryMin; }
    public void setBaseSalaryMin(Long baseSalaryMin) { this.baseSalaryMin = baseSalaryMin; }
    public Long getBaseSalaryMax() { return baseSalaryMax; }
    public void setBaseSalaryMax(Long baseSalaryMax) { this.baseSalaryMax = baseSalaryMax; }
}
