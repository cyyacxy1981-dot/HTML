/**
 * 职位数据访问接口
 */
package com.example.demo.repository;

import com.example.demo.entity.PositionMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionMasterRepository extends JpaRepository<PositionMaster, String> {
}
