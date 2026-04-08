package edu.campus.request.interfaces.rest.dto.request;

public class AddProcessRecordRequestDTO {
    
    private String action;
    private String comment;
    
    // Getters and Setters
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}