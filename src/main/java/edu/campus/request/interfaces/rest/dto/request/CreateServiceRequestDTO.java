package edu.campus.request.interfaces.rest.dto.request;

public class CreateServiceRequestDTO {
    
    private String itemType;
    private String content;
    private String[] attachments;
    
    // 教室借用专用字段
    private String borrowDate;
    private String timeSlot;
    private String classroomType;
    private String purpose;
    private Integer expectedParticipants;
    
    // Getters and Setters
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public String[] getAttachments() { return attachments; }
    public void setAttachments(String[] attachments) { this.attachments = attachments; }
    
    public String getBorrowDate() { return borrowDate; }
    public void setBorrowDate(String borrowDate) { this.borrowDate = borrowDate; }
    
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    
    public String getClassroomType() { return classroomType; }
    public void setClassroomType(String classroomType) { this.classroomType = classroomType; }
    
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    
    public Integer getExpectedParticipants() { return expectedParticipants; }
    public void setExpectedParticipants(Integer expectedParticipants) { this.expectedParticipants = expectedParticipants; }
}