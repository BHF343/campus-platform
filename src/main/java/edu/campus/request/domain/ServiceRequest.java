package edu.campus.request.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "service_request")
public class ServiceRequest {

    @Id
    private String id;
    
    @Enumerated(EnumType.STRING)
    private RequestType requestType;
    
    private String applicantId;
    private String content;
    
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id")
    private List<Attachment> attachments = new ArrayList<>();
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id")
    private List<ProcessRecord> processRecords = new ArrayList<>();
    
    // ========== 教室借用申请特定字段 ==========
    private String borrowDate;        // 借用日期
    private String timeSlot;          // 时间段
    private String classroomType;     // 教室类型
    private String purpose;           // 借用用途
    private Integer expectedParticipants; // 预计参与人数
    // =====================================

    // JPA 要求无参构造函数
    protected ServiceRequest() {}
    
    // 完整构造函数（10个参数）
    public ServiceRequest(String id, RequestType requestType, String applicantId, String content, 
                          ApplicationStatus status, String borrowDate, String timeSlot, 
                          String classroomType, String purpose, Integer expectedParticipants) {
        this.id = Objects.requireNonNull(id);
        this.requestType = Objects.requireNonNull(requestType);
        this.applicantId = Objects.requireNonNull(applicantId);
        this.content = Objects.requireNonNull(content);
        this.status = Objects.requireNonNull(status);
        this.borrowDate = borrowDate;
        this.timeSlot = timeSlot;
        this.classroomType = classroomType;
        this.purpose = purpose;
        this.expectedParticipants = expectedParticipants;
    }

    /**
     * 思考为什么现阶段没有暴露给interfaces
     */
    public void addAttachment(Attachment attachment) {
        this.attachments.add(Objects.requireNonNull(attachment));
    }

    public void submit(String actorId) {
        // 教室借用申请的特定验证
        if (requestType == RequestType.CLASSROOM_BORROW) {
            if (borrowDate == null || borrowDate.trim().isEmpty()) {
                throw new IllegalStateException("请选择借用日期");
            }
            if (purpose == null || purpose.trim().isEmpty()) {
                throw new IllegalStateException("请填写借用用途");
            }
        }
        transitTo(ApplicationStatus.SUBMITTED);
        processRecords.add(new ProcessRecord(actorId, "submit", "学生提交申请", LocalDateTime.now()));
    }

    public void startProcessing(String actorId) {
        transitTo(ApplicationStatus.PROCESSING);
        processRecords.add(new ProcessRecord(actorId, "startProcessing", "办理人员开始处理", LocalDateTime.now()));
    }

    public void returnForMoreInfo(String actorId, String comment) {
        transitTo(ApplicationStatus.RETURNED);
        processRecords.add(new ProcessRecord(actorId, "returnForMoreInfo", comment, LocalDateTime.now()));
    }

    public void resubmit(String actorId) {
        transitTo(ApplicationStatus.SUBMITTED);
        processRecords.add(new ProcessRecord(actorId, "resubmit", "学生补充材料后再次提交", LocalDateTime.now()));
    }

    public void approve(String actorId, String comment) {
        transitTo(ApplicationStatus.APPROVED);
        processRecords.add(new ProcessRecord(actorId, "approve", comment, LocalDateTime.now()));
    }

    public void transitTo(ApplicationStatus target) {
        if (!status.canTransitTo(target)) {
            throw new IllegalStateException("Illegal status transition: " + status + " -> " + target);
        }
        this.status = target;
    }

    public boolean canSubmit() { return status.canTransitTo(ApplicationStatus.SUBMITTED); }
    public boolean canStartProcessing() { return status.canTransitTo(ApplicationStatus.PROCESSING); }
    public boolean canReturnForMoreInfo() { return status.canTransitTo(ApplicationStatus.RETURNED); }
    public boolean canResubmit() { return status == ApplicationStatus.RETURNED; }
    public boolean canApprove() { return status.canTransitTo(ApplicationStatus.APPROVED); }

    public String currentHint() {
        return switch (status) {
            case DRAFT -> "当前尚未提交，学生应执行 submit()";
            case SUBMITTED -> "当前已提交，办理人员可执行 startProcessing()";
            case PROCESSING -> "当前处理中，可执行 returnForMoreInfo() 或 approve()";
            case RETURNED -> "当前已退回，学生应补充材料后执行 resubmit()";
            case APPROVED -> "当前流程已结束，可在页面展示处理结果";
        };
    }

    // ========== Getters ==========
    public String getId() { return id; }
    public RequestType getRequestType() { return requestType; }
    public String getApplicantId() { return applicantId; }
    public String getContent() { return content; }
    public ApplicationStatus getStatus() { return status; }
    public List<Attachment> getAttachments() { return List.copyOf(attachments); }
    public List<ProcessRecord> getProcessRecords() { return List.copyOf(processRecords); }
    
    // ========== 教室借用字段的 Getters and Setters ==========
    public String getBorrowDate() { return borrowDate; }
    public void setBorrowDate(String borrowDate) { this.borrowDate = borrowDate; }
    
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    
    public String getClassroomType() { return classroomType; }
    public void setClassroomType(String classroomType) { this.classroomType = classroomType; }
    
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    
    public Integer getExpectedParticipants() { return expectedParticipants; }
    public void setExpectedParticipants(Integer expectedParticipants) { this.expectedParticipants = expectedParticipants; }
}
