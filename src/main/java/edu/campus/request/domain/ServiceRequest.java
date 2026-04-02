package edu.campus.request.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ServiceRequest {

    private final String id;
    private final RequestType requestType;
    private final String applicantId;
    private final String content;
    private ApplicationStatus status;
    private final List<Attachment> attachments = new ArrayList<>();
    private final List<ProcessRecord> processRecords = new ArrayList<>();

    public ServiceRequest(String id, RequestType requestType, String applicantId, String content, ApplicationStatus status) {
        this.id = Objects.requireNonNull(id);
        this.requestType = Objects.requireNonNull(requestType);
        this.applicantId = Objects.requireNonNull(applicantId);
        this.content = Objects.requireNonNull(content);
        this.status = Objects.requireNonNull(status);
    }

    /**
     * 思考为什么现阶段没有暴露给interfaces
     */
    public void addAttachment(Attachment attachment) {
        this.attachments.add(Objects.requireNonNull(attachment));
    }

    public void submit(String actorId) {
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

    public String getId() { return id; }
    public RequestType getRequestType() { return requestType; }
    public String getApplicantId() { return applicantId; }
    public String getContent() { return content; }
    public ApplicationStatus getStatus() { return status; }
    public List<Attachment> getAttachments() { return List.copyOf(attachments); }
    public List<ProcessRecord> getProcessRecords() { return List.copyOf(processRecords); }
}
