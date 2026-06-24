/**
 * 职位管理服务
 */
package com.example.demo.service;

import com.example.demo.entity.PositionMaster;
import com.example.demo.repository.PositionMasterRepository;
import org.springframework.stereotype.Service;

@Service
public class PositionMasterService extends BaseService<PositionMaster, String> {
    public PositionMasterService(PositionMasterRepository repo) { super(repo); }
}
