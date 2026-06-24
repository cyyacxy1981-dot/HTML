/**
 * 请假记录服务
 */
package com.example.demo.service;

import com.example.demo.entity.LeaveRecord;
import com.example.demo.repository.LeaveRecordRepository;
import org.springframework.stereotype.Service;

@Service
public class LeaveRecordService extends BaseService<LeaveRecord, Long> {
    public LeaveRecordService(LeaveRecordRepository repo) { super(repo); }
}
