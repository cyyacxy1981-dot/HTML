/**
 * 部门管理服务
 */
package com.example.demo.service;

import com.example.demo.entity.DeptMaster;
import com.example.demo.repository.DeptMasterRepository;
import org.springframework.stereotype.Service;

@Service
public class DeptMasterService extends BaseService<DeptMaster, String> {
    public DeptMasterService(DeptMasterRepository repo) { super(repo); }
}
