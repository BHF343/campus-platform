package edu.campus.announcement.interfaces.rest.dto.response;

public class AnnouncementSummaryVO {
    private String id;
    private String title;
    private String summary;
    private String publishedAt;
    
    public AnnouncementSummaryVO(String id, String title, String summary, String publishedAt) {
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.publishedAt = publishedAt;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    
    public String getPublishedAt() { return publishedAt; }
    public void setPublishedAt(String publishedAt) { this.publishedAt = publishedAt; }
}
