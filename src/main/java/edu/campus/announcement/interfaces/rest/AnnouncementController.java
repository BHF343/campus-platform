package edu.campus.announcement.interfaces.rest;

import edu.campus.announcement.application.AnnouncementService;
import edu.campus.announcement.domain.Announcement;
import edu.campus.shared.interfaces.rest.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/announcements")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @GetMapping
    public ApiResponse<List<Announcement>> getAllAnnouncements() {
        List<Announcement> announcements = announcementService.findAll();
        return ApiResponse.success(announcements);
    }

    @GetMapping("/{id}")
    public ApiResponse<Announcement> getAnnouncementById(@PathVariable String id) {
        Announcement announcement = announcementService.findById(id)
                .orElseThrow(() -> new RuntimeException("公告不存在: " + id));
        return ApiResponse.success(announcement);
    }

    @PostMapping
    public ApiResponse<Announcement> createAnnouncement(@RequestBody Announcement announcement) {
        Announcement saved = announcementService.save(announcement);
        return ApiResponse.success(saved);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAnnouncement(@PathVariable String id) {
        announcementService.deleteById(id);
        return ApiResponse.success(null);
    }
}
