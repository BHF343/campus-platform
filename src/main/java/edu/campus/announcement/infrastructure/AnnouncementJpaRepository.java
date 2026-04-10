package edu.campus.announcement.infrastructure;

import edu.campus.announcement.domain.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnouncementJpaRepository extends JpaRepository<Announcement, String> {
}
