package edu.campus.announcement.application;

import edu.campus.announcement.domain.Announcement;
import edu.campus.announcement.infrastructure.AnnouncementDemoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnnouncementQueryService {

    private final AnnouncementDemoRepository repository;

    public AnnouncementQueryService(AnnouncementDemoRepository repository) {
        this.repository = repository;
    }

    public List<Announcement> findAll() {
        return repository.findAll();
    }
}
