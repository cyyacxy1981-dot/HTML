/**
 * 薪资日志服务
 */
package com.example.demo.service;

import com.example.demo.entity.SalaryLog;
import com.example.demo.repository.SalaryLogRepository;
import org.springframework.stereotype.Service;

@Service
public class SalaryLogService extends BaseService<SalaryLog, Long> {
    public SalaryLogService(SalaryLogRepository repo) { super(repo); }
}
