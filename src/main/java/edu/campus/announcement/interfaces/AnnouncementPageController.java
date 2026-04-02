package edu.campus.announcement.interfaces;

import edu.campus.announcement.application.AnnouncementQueryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;

@Controller
public class AnnouncementPageController {

    private final AnnouncementQueryService queryService;

    public AnnouncementPageController(AnnouncementQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/demo/announcement")
    public String demo(Model model) {
        model.addAttribute("announcements", queryService.findAll());
        model.addAttribute("now", LocalDateTime.now());
        return "announcement-demo";
    }
}
