package edu.campus.request.interfaces.rest;

import edu.campus.request.application.RequestService;
import edu.campus.request.domain.ServiceRequest;
import edu.campus.shared.interfaces.rest.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/requests")
public class ServiceRequestController {

    @Autowired
    private RequestService requestService;

    @GetMapping
    public ApiResponse<java.util.List<ServiceRequest>> getAllRequests() {
        return ApiResponse.success(requestService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<ServiceRequest> getRequestById(@PathVariable String id) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        return ApiResponse.success(request);
    }

    @PostMapping
    public ApiResponse<ServiceRequest> createRequest(@RequestBody ServiceRequest request) {
        ServiceRequest saved = requestService.save(request);
        return ApiResponse.success(saved);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteRequest(@PathVariable String id) {
        requestService.deleteById(id);
        return ApiResponse.success(null);
    }

    // ========== 状态流转 API ==========

    /**
     * 提交申请 (DRAFT → SUBMITTED)
     */
    @PostMapping("/{id}/submit")
    public ApiResponse<ServiceRequest> submit(@PathVariable String id, @RequestBody Map<String, String> body) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        String actorId = body.getOrDefault("actorId", "system");
        request.submit(actorId);
        ServiceRequest saved = requestService.save(request);
        return ApiResponse.success(saved);
    }

    /**
     * 开始处理 (SUBMITTED → PROCESSING)
     */
    @PostMapping("/{id}/start-processing")
    public ApiResponse<ServiceRequest> startProcessing(@PathVariable String id, @RequestBody Map<String, String> body) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        String actorId = body.getOrDefault("actorId", "system");
        request.startProcessing(actorId);
        ServiceRequest saved = requestService.save(request);
        return ApiResponse.success(saved);
    }

    /**
     * 退回补充材料 (PROCESSING → RETURNED)
     */
    @PostMapping("/{id}/return")
    public ApiResponse<ServiceRequest> returnForMoreInfo(@PathVariable String id, @RequestBody Map<String, String> body) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        String actorId = body.getOrDefault("actorId", "system");
        String comment = body.getOrDefault("comment", "请补充材料");
        request.returnForMoreInfo(actorId, comment);
        ServiceRequest saved = requestService.save(request);
        return ApiResponse.success(saved);
    }

    /**
     * 重新提交 (RETURNED → SUBMITTED)
     */
    @PostMapping("/{id}/resubmit")
    public ApiResponse<ServiceRequest> resubmit(@PathVariable String id, @RequestBody Map<String, String> body) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        String actorId = body.getOrDefault("actorId", "system");
        request.resubmit(actorId);
        ServiceRequest saved = requestService.save(request);
        return ApiResponse.success(saved);
    }

    /**
     * 审核通过 (PROCESSING → APPROVED)
     */
    @PostMapping("/{id}/approve")
    public ApiResponse<ServiceRequest> approve(@PathVariable String id, @RequestBody Map<String, String> body) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        String actorId = body.getOrDefault("actorId", "system");
        String comment = body.getOrDefault("comment", "审核通过");
        request.approve(actorId, comment);
        ServiceRequest saved = requestService.save(request);
        return ApiResponse.success(saved);
    }

    /**
     * 获取当前状态提示
     */
    @GetMapping("/{id}/hint")
    public ApiResponse<String> getHint(@PathVariable String id) {
        ServiceRequest request = requestService.findById(id)
                .orElseThrow(() -> new RuntimeException("申请不存在: " + id));
        return ApiResponse.success(request.currentHint());
    }
}
