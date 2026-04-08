package edu.campus.shared.demo;

import edu.campus.announcement.domain.Announcement;
import edu.campus.announcement.domain.AudienceScope;
import edu.campus.request.domain.ApplicationStatus;
import edu.campus.request.domain.Attachment;
import edu.campus.request.domain.RequestType;
import edu.campus.request.domain.ServiceRequest;

import java.time.LocalDateTime;
import java.util.List;

public final class DemoDataFactory {

    private DemoDataFactory() {
    }

    public static List<Announcement> sampleAnnouncements() {
        return List.of(
                Announcement.active(
                        "ann-001",
                        "校园网络维护通知",
                        "本周六 22:00~24:00 部分网络服务暂停，请提前安排学习与提交任务。",
                        "admin-01",
                        AudienceScope.ALL,
                        LocalDateTime.now().minusHours(2)
                ),
                Announcement.active(
                        "ann-002",
                        "图书馆讲座预告",
                        "信息素养讲座将于明天下午举行，欢迎报名参加。",
                        "admin-02",
                        AudienceScope.STUDENT,
                        LocalDateTime.now().plusHours(3)
                )
        );
    }

    public static List<ServiceRequest> requestTemplatesForStudentsToImplement() {
        // 宿舍报修申请（不需要教室借用字段，传入null或默认值）
        ServiceRequest draft = new ServiceRequest(
            "req-001", RequestType.DORM_REPAIR, "student-01", "空调无法启动", 
            ApplicationStatus.DRAFT, null, null, null, null, null
        );
        draft.addAttachment(new Attachment("repair-photo.jpg", "image/jpeg"));

        // 教室借用申请（需要填写教室借用字段）
        ServiceRequest returned = new ServiceRequest(
            "req-002", RequestType.CLASSROOM_BORROW, "student-02", "申请周末答辩排练教室", 
            ApplicationStatus.RETURNED, "2026-04-15", "14:00-17:00", "多媒体教室", 
            "毕业设计答辩排练", 30
        );
        returned.addAttachment(new Attachment("plan.pdf", "application/pdf"));

        // 请假申请（不需要教室借用字段，传入null或默认值）
        ServiceRequest processing = new ServiceRequest(
            "req-003", RequestType.LEAVE_REQUEST, "student-03", "申请参加竞赛请假半天", 
            ApplicationStatus.PROCESSING, null, null, null, null, null
        );
        processing.addAttachment(new Attachment("competition-notice.pdf", "application/pdf"));

        return List.of(draft, returned, processing);
    }
}