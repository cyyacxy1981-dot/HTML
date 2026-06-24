/**
 * 月度考评服务
 */
package com.example.demo.service;

import com.example.demo.entity.MonthlyScore;
import com.example.demo.repository.MonthlyScoreRepository;
import org.springframework.stereotype.Service;

@Service
public class MonthlyScoreService extends BaseService<MonthlyScore, Long> {
    public MonthlyScoreService(MonthlyScoreRepository repo) { super(repo); }
}
