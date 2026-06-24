/**
 * 薪资日志控制器
 * 提供薪资变更记录的CRUD接口 (api/salaries/**)
 */
package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.SalaryLog;
import com.example.demo.service.SalaryLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
public class SalaryLogController {

    private final SalaryLogService service;

    public SalaryLogController(SalaryLogService service) { this.service = service; }

    @GetMapping
    /**
     * 全件取得
     */
        public ResponseEntity<ApiResponse<List<SalaryLog>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    /**
     * ID指定で1件取得
     */
        public ResponseEntity<ApiResponse<SalaryLog>> get(@PathVariable Long id) {
        return service.findById(id)
                .map(d -> ResponseEntity.ok(ApiResponse.ok(d)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("薪资记录不存在")));
    }

    @PostMapping
    /**
     * 新規作成
     */
        public ResponseEntity<ApiResponse<SalaryLog>> create(@RequestBody SalaryLog entity) {
        return ResponseEntity.ok(ApiResponse.ok("创建成功", service.save(entity)));
    }

    @PutMapping("/{id}")
    /**
     * 更新
     */
        public ResponseEntity<ApiResponse<SalaryLog>> update(@PathVariable Long id, @RequestBody SalaryLog entity) {
        try {
            entity.setLogId(id);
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
