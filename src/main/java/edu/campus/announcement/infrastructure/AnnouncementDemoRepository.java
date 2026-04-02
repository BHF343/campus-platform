package edu.campus.announcement.infrastructure;

import edu.campus.announcement.domain.Announcement;
import edu.campus.shared.demo.DemoDataFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnnouncementDemoRepository {

    public List<Announcement> findAll() {
        return DemoDataFactory.sampleAnnouncements();
    }
}
