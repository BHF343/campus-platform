package edu.campus.announcement.interfaces.rest;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.campus.announcement.domain.Announcement;
import edu.campus.announcement.interfaces.rest.dto.response.AnnouncementDetailVO;
import edu.campus.announcement.interfaces.rest.dto.response.AnnouncementSummaryVO;
import edu.campus.shared.demo.DemoDataFactory;
import edu.campus.shared.interfaces.rest.response.ApiResponse;

@RestController
@RequestMapping("/api/v1/announcements")
public class AnnouncementController {
    
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * 获取公告列表
     * GET /api/v1/announcements
     */
    @GetMapping
    public ApiResponse<List<AnnouncementSummaryVO>> listAnnouncements() {
        List<Announcement> announcements = DemoDataFactory.sampleAnnouncements();
        
        List<AnnouncementSummaryVO> result = announcements.stream()
            .map(a -> new AnnouncementSummaryVO(
                a.getId(),
                a.getTitle(),
                a.getContent().length() > 50 ? a.getContent().substring(0, 50) + "..." : a.getContent(),
                a.getPublishAt() != null ? a.getPublishAt().format(FORMATTER) : ""
            ))
            .collect(Collectors.toList());
        
        return ApiResponse.success(result);
    }
    
    /**
     * 获取公告详情
     * GET /api/v1/announcements/{id}
     */
    @GetMapping("/{id}")
    public ApiResponse<AnnouncementDetailVO> getAnnouncement(@PathVariable String id) {
        List<Announcement> announcements = DemoDataFactory.sampleAnnouncements();
        
        Announcement announcement = announcements.stream()
            .filter(a -> a.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("公告不存在: " + id));
        
        AnnouncementDetailVO detail = new AnnouncementDetailVO(
            announcement.getId(),
            announcement.getTitle(),
            announcement.getContent(),
            announcement.getPublisherId(),
            announcement.getAudienceScope() != null ? announcement.getAudienceScope().name() : "ALL",
            announcement.getPublishAt() != null ? announcement.getPublishAt().format(FORMATTER) : ""
        );
        
        return ApiResponse.success(detail);
    }
}
