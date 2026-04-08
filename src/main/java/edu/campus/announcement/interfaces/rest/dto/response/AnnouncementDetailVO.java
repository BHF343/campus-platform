package edu.campus.announcement.interfaces.rest.dto.response;

public class AnnouncementDetailVO {
    private String id;
    private String title;
    private String content;
    private String publisherId;
    private String scope;
    private String publishedAt;
    
    public AnnouncementDetailVO(String id, String title, String content, 
                                String publisherId, String scope, String publishedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.publisherId = publisherId;
        this.scope = scope;
        this.publishedAt = publishedAt;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public String getPublisherId() { return publisherId; }
    public void setPublisherId(String publisherId) { this.publisherId = publisherId; }
    
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    
    public String getPublishedAt() { return publishedAt; }
    public void setPublishedAt(String publishedAt) { this.publishedAt = publishedAt; }
}
