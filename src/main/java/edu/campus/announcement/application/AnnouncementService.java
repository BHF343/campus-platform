package edu.campus.announcement.application;

import edu.campus.announcement.domain.Announcement;
import edu.campus.announcement.infrastructure.AnnouncementJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AnnouncementService {

    @Autowired
    private AnnouncementJpaRepository announcementRepository;

    @Transactional(readOnly = true)
    public List<Announcement> findAll() {
        return announcementRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Announcement> findById(String id) {
        return announcementRepository.findById(id);
    }

    public Announcement save(Announcement announcement) {
        return announcementRepository.save(announcement);
    }

    public void deleteById(String id) {
        announcementRepository.deleteById(id);
    }

    public boolean existsById(String id) {
        return announcementRepository.existsById(id);
    }
}
