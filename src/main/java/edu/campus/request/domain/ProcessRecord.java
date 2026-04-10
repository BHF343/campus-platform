package edu.campus.request.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "process_record")
public class ProcessRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String actorId;
    private String action;
    private String comment;
    private LocalDateTime happenedAt;

    protected ProcessRecord() {}

    public ProcessRecord(String actorId, String action, String comment, LocalDateTime happenedAt) {
        this.actorId = actorId;
        this.action = action;
        this.comment = comment;
        this.happenedAt = happenedAt;
    }

    public String getId() { return id; }
    public String getActorId() { return actorId; }
    public String getAction() { return action; }
    public String getComment() { return comment; }
    public LocalDateTime getHappenedAt() { return happenedAt; }

    public void setId(String id) { this.id = id; }
    public void setActorId(String actorId) { this.actorId = actorId; }
    public void setAction(String action) { this.action = action; }
    public void setComment(String comment) { this.comment = comment; }
    public void setHappenedAt(LocalDateTime happenedAt) { this.happenedAt = happenedAt; }
}
