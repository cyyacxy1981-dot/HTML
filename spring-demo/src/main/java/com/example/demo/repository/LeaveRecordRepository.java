/**
 * 请假记录数据访问接口
 */
package com.example.demo.repository;

import com.example.demo.entity.LeaveRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveRecordRepository extends JpaRepository<LeaveRecord, Long> {
}
