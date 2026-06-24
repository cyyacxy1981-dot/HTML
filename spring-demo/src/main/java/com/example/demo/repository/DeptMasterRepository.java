/**
 * 部门数据访问接口
 */
package com.example.demo.repository;

import com.example.demo.entity.DeptMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeptMasterRepository extends JpaRepository<DeptMaster, String> {
}
