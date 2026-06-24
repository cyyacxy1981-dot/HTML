package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MONTHLY_SCORE")
public class MonthlyScore {

    @Id
    @Column(name = "SCORE_ID", nullable = false)
    private Long scoreId;

    @Column(name = "EMP_ID", nullable = false)
    private Long empId;

    @Column(name = "EVAL_YEAR", nullable = false)
    private Long evalYear;

    @Column(name = "EVAL_MONTH", nullable = false)
    private Long evalMonth;

    @Column(name = "SCORE", nullable = false)
    private Long score;

    @Column(name = "EVAL_COMMENT", length = 100)
    private String evalComment;

    public MonthlyScore() {}

    public Long getScoreId() { return scoreId; }
    public void setScoreId(Long scoreId) { this.scoreId = scoreId; }
    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }
    public Long getEvalYear() { return evalYear; }
    public void setEvalYear(Long evalYear) { this.evalYear = evalYear; }
    public Long getEvalMonth() { return evalMonth; }
    public void setEvalMonth(Long evalMonth) { this.evalMonth = evalMonth; }
    public Long getScore() { return score; }
    public void setScore(Long score) { this.score = score; }
    public String getEvalComment() { return evalComment; }
    public void setEvalComment(String evalComment) { this.evalComment = evalComment; }
}
