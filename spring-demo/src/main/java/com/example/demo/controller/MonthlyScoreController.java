/**
 * 月次評価コントローラー
 * 月次評価のCRUDインタフェースを提供 (api/scores/**)
 */
package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.MonthlyScore;
import com.example.demo.service.MonthlyScoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scores")
public class MonthlyScoreController {

    private final MonthlyScoreService service;

    public MonthlyScoreController(MonthlyScoreService service) { this.service = service; }

    @GetMapping
    /**
     * 全件取得
     */
        public ResponseEntity<ApiResponse<List<MonthlyScore>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    /**
     * ID指定で1件取得
     */
        public ResponseEntity<ApiResponse<MonthlyScore>> get(@PathVariable Long id) {
        return service.findById(id)
                .map(d -> ResponseEntity.ok(ApiResponse.ok(d)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("考评记录不存在")));
    }

    @PostMapping
    /**
     * 新規作成
     */
        public ResponseEntity<ApiResponse<MonthlyScore>> create(@RequestBody MonthlyScore entity) {
        return ResponseEntity.ok(ApiResponse.ok("创建成功", service.save(entity)));
    }

    @PutMapping("/{id}")
    /**
     * 更新
     */
        public ResponseEntity<ApiResponse<MonthlyScore>> update(@PathVariable Long id, @RequestBody MonthlyScore entity) {
        try {
            entity.setScoreId(id);
            return ResponseEntity.ok(ApiResponse.ok("更新成功", service.update(id, entity)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    /**
     * 削除
     */
        public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok(ApiResponse.ok("删除成功", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }
}
