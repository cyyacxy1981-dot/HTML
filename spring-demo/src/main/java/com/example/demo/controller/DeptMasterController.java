/**
 * 部署管理コントローラー
 * 部署テーブルのCRUDインタフェースを提供 (api/depts/**)
 */
package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.DeptMaster;
import com.example.demo.service.DeptMasterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/depts")
public class DeptMasterController {

    private final DeptMasterService service;

    public DeptMasterController(DeptMasterService service) { this.service = service; }

    @GetMapping
    /**
     * 全件取得
     */
        public ResponseEntity<ApiResponse<List<DeptMaster>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    /**
     * ID指定で1件取得
     */
        public ResponseEntity<ApiResponse<DeptMaster>> get(@PathVariable String id) {
        return service.findById(id)
                .map(d -> ResponseEntity.ok(ApiResponse.ok(d)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("部门不存在")));
    }

    @PostMapping
    /**
     * 新規作成
     */
        public ResponseEntity<ApiResponse<DeptMaster>> create(@RequestBody DeptMaster entity) {
        return ResponseEntity.ok(ApiResponse.ok("创建成功", service.save(entity)));
    }

    @PutMapping("/{id}")
    /**
     * 更新
     */
        public ResponseEntity<ApiResponse<DeptMaster>> update(@PathVariable String id, @RequestBody DeptMaster entity) {
        try {
            entity.setDeptCd(id);
            return ResponseEntity.ok(ApiResponse.ok("更新成功", service.update(id, entity)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    /**
     * 削除
     */
        public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok(ApiResponse.ok("删除成功", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }
}
