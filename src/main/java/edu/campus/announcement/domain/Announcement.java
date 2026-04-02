package edu.campus.announcement.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Announcement {

    private final String id;
    private String title;
    private String content;
    private final String publisherId;
    private AudienceScope audienceScope;
    private LocalDateTime publishAt;
    private AnnouncementStatus status;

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
}
