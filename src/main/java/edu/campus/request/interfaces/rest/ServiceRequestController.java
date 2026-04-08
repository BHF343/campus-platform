package edu.campus.request.interfaces.rest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.campus.request.domain.ApplicationStatus;
import edu.campus.request.domain.RequestType;
import edu.campus.request.domain.ServiceRequest;
import edu.campus.request.interfaces.rest.dto.request.AddProcessRecordRequestDTO;
import edu.campus.request.interfaces.rest.dto.request.CreateServiceRequestDTO;
import edu.campus.shared.demo.DemoDataFactory;
import edu.campus.shared.interfaces.rest.response.ApiResponse;

@RestController
@RequestMapping("/api/v1/requests")
public class ServiceRequestController {
    
    // 使用内存存储模拟数据库（实验三阶段）
    private static final ConcurrentHashMap<String, ServiceRequest> requestStore = new ConcurrentHashMap<>();
    
    public ServiceRequestController() {
        // 初始化演示数据
        List<ServiceRequest> templates = DemoDataFactory.requestTemplatesForStudentsToImplement();
        for (ServiceRequest req : templates) {
            requestStore.put(req.getId(), req);
        }
    }
    
    /**
     * 创建办事申请
     * POST /api/v1/requests
     */
    @PostMapping
    public ApiResponse<ServiceRequest> createRequest(@RequestBody CreateServiceRequestDTO dto) {
    	System.out.println("=== 收到创建请求 ===");
    	System.out.println("itemType: " + dto.getItemType());
    	System.out.println("content: " + dto.getContent());
        String id = "req-" + UUID.randomUUID().toString().substring(0, 8);
        
        // 转换 itemType 字符串为 RequestType 枚举
        RequestType requestType;
        String itemType = dto.getItemType();
        if (itemType == null) {
            requestType = RequestType.CLASSROOM_BORROW;
        } else {
            switch (itemType) {
                case "DormitoryRepair":
                    requestType = RequestType.DORM_REPAIR;
                    break;
                case "LeaveRequest":
                    requestType = RequestType.LEAVE_REQUEST;
                    break;
                case "ClassroomBorrow":
                default:
                    requestType = RequestType.CLASSROOM_BORROW;
            }
        }
        
        ServiceRequest request = new ServiceRequest(
            id, requestType, "student-001", dto.getContent(),
            ApplicationStatus.DRAFT,
            dto.getBorrowDate(), dto.getTimeSlot(), dto.getClassroomType(),
            dto.getPurpose(), dto.getExpectedParticipants()
        );
        
        requestStore.put(id, request);
        return ApiResponse.success(request);
    }
    
    /**
     * 获取申请详情
     * GET /api/v1/requests/{id}
     */
    @GetMapping("/{id}")
    public ApiResponse<ServiceRequest> getRequest(@PathVariable String id) {
        ServiceRequest request = requestStore.get(id);
        if (request == null) {
            throw new RuntimeException("申请不存在: " + id);
        }
        return ApiResponse.success(request);
    }
    
    /**
     * 新增处理记录
     * POST /api/v1/requests/{id}/process-records
     */
    @PostMapping("/{id}/process-records")
    public ApiResponse<ServiceRequest> addProcessRecord(
            @PathVariable String id,
            @RequestBody AddProcessRecordRequestDTO dto) {
        
        ServiceRequest request = requestStore.get(id);
        if (request == null) {
            throw new RuntimeException("申请不存在: " + id);
        }
        
        // 根据 action 执行对应的状态转换
        String action = dto.getAction();
        String comment = dto.getComment();
        
        switch (action) {
            case "SUBMIT":
                request.submit("student-001");
                break;
            case "START_PROCESSING":
                request.startProcessing("staff-001");
                break;
            case "RETURN":
                request.returnForMoreInfo("staff-001", comment != null ? comment : "请补充材料");
                break;
            case "RESUBMIT":
                request.resubmit("student-001");
                break;
            case "APPROVE":
                request.approve("staff-001", comment != null ? comment : "审核通过");
                break;
            default:
                throw new RuntimeException("不支持的操作: " + action);
        }
        
        requestStore.put(id, request);
        return ApiResponse.success(request);
    }
}
