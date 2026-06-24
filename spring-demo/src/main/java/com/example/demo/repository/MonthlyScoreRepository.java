/**
 * 月度考评数据访问接口
 */
package com.example.demo.repository;

import com.example.demo.entity.MonthlyScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonthlyScoreRepository extends JpaRepository<MonthlyScore, Long> {
}
