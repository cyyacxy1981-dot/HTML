/**
 * 薪资日志数据访问接口
 */
package com.example.demo.repository;

import com.example.demo.entity.SalaryLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaryLogRepository extends JpaRepository<SalaryLog, Long> {
}
