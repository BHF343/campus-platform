package edu.campus.announcement.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "announcement")
public class Announcement {

    @Id
    private String id;
    private String title;
    private String content;
    private String publisherId;
    
    @Enumerated(EnumType.STRING)
    private AudienceScope audienceScope;
    
    private LocalDateTime publishAt;
    
    @Enumerated(EnumType.STRING)
    private AnnouncementStatus status;

    protected Announcement() {}

    public Announcement(String id,
                        String title,
                        String content,
                        String publisherId,
                        AudienceScope audienceScope,
                        LocalDateTime publishAt,
                        AnnouncementStatus status) {
        this.id = Objects.requireNonNull(id);
        this.title = Objects.requireNonNull(title);
        this.content = Objects.requireNonNull(content);
        this.publisherId = Objects.requireNonNull(publisherId);
        this.audienceScope = Objects.requireNonNull(audienceScope);
        this.publishAt = Objects.requireNonNull(publishAt);
        this.status = Objects.requireNonNull(status);
    }

    public static Announcement active(String id,
                                      String title,
                                      String content,
                                      String publisherId,
                                      AudienceScope audienceScope,
                                      LocalDateTime publishAt) {
        return new Announcement(id, title, content, publisherId, audienceScope, publishAt, AnnouncementStatus.PUBLISHED);
    }

    public boolean isVisibleAt(LocalDateTime time) {
        return status == AnnouncementStatus.PUBLISHED && !publishAt.isAfter(time);
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getPublisherId() { return publisherId; }
    public AudienceScope getAudienceScope() { return audienceScope; }
    public LocalDateTime getPublishAt() { return publishAt; }
    public AnnouncementStatus getStatus() { return status; }

    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }
    public void setPublisherId(String publisherId) { this.publisherId = publisherId; }
    public void setAudienceScope(AudienceScope audienceScope) { this.audienceScope = audienceScope; }
    public void setPublishAt(LocalDateTime publishAt) { this.publishAt = publishAt; }
    public void setStatus(AnnouncementStatus status) { this.status = status; }
}
