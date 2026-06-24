/**
 * 職位管理コントローラー
 * 職位テーブルのCRUDインタフェースを提供 (api/positions/**)
 */
package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.PositionMaster;
import com.example.demo.service.PositionMasterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class PositionMasterController {

    private final PositionMasterService service;

    public PositionMasterController(PositionMasterService service) { this.service = service; }

    @GetMapping
    /**
     * 全件取得
     */
        public ResponseEntity<ApiResponse<List<PositionMaster>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    /**
     * ID指定で1件取得
     */
        public ResponseEntity<ApiResponse<PositionMaster>> get(@PathVariable String id) {
        return service.findById(id)
                .map(d -> ResponseEntity.ok(ApiResponse.ok(d)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("职位不存在")));
    }

    @PostMapping
    /**
     * 新規作成
     */
        public ResponseEntity<ApiResponse<PositionMaster>> create(@RequestBody PositionMaster entity) {
        return ResponseEntity.ok(ApiResponse.ok("创建成功", service.save(entity)));
    }

    @PutMapping("/{id}")
    /**
     * 更新
     */
        public ResponseEntity<ApiResponse<PositionMaster>> update(@PathVariable String id, @RequestBody PositionMaster entity) {
        try {
            entity.setPositionCd(id);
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
