package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.LeaveRecord;
import com.example.demo.service.LeaveRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRecordController {

    private final LeaveRecordService service;

    public LeaveRecordController(LeaveRecordService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LeaveRecord>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LeaveRecord>> get(@PathVariable Long id) {
        return service.findById(id)
                .map(d -> ResponseEntity.ok(ApiResponse.ok(d)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("请假记录不存在")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LeaveRecord>> create(@RequestBody LeaveRecord entity) {
        return ResponseEntity.ok(ApiResponse.ok("创建成功", service.save(entity)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LeaveRecord>> update(@PathVariable Long id, @RequestBody LeaveRecord entity) {
        try {
            entity.setLeaveId(id);
            return ResponseEntity.ok(ApiResponse.ok("更新成功", service.update(id, entity)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.ok(ApiResponse.ok("删除成功", null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(ApiResponse.error(e.getMessage()));
        }
    }
}
