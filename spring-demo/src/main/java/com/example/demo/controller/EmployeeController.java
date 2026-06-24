/**
 * 従業員管理コントローラー
 * 従業員テーブルのCRUD及び多条件検索インタフェースを提供 (api/employees/**)
 */
package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.EmployeeSearchCriteria;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping
    /**
     * 全件取得
     */
        public ResponseEntity<ApiResponse<List<Employee>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    /**
     * ID指定で1件取得
     */
        public ResponseEntity<ApiResponse<Employee>> get(@PathVariable Long id) {
        return service.findById(id)
                .map(d -> ResponseEntity.ok(ApiResponse.ok(d)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("?????")));
    }

    @PostMapping
    /**
     * 新規作成
     */
        public ResponseEntity<ApiResponse<Employee>> create(@RequestBody Employee entity) {
        return ResponseEntity.ok(ApiResponse.ok("????", service.save(entity)));
    }

    @PutMapping("/{id}")
    /**
     * 更新
     */
        public ResponseEntity<ApiResponse<Employee>> update(@PathVariable Long id, @RequestBody Employee entity) {
        try {
            entity.setEmpId(id);
            return ResponseEntity.ok(ApiResponse.ok("????", service.update(id, entity)));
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
            return ResponseEntity.ok(ApiResponse.ok("????", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }

    @PostMapping("/search")
    /**
     * 多条件検索
     */
        public ResponseEntity<ApiResponse<List<Employee>>> search(@RequestBody EmployeeSearchCriteria criteria) {
        List<Employee> results = service.search(criteria);
        return ResponseEntity.ok(ApiResponse.ok("??????" + results.size() + "?", results));
    }
}
