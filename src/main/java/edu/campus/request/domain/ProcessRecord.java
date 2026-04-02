package edu.campus.request.domain;

import java.time.LocalDateTime;

public record ProcessRecord(String actorId, String action, String comment, LocalDateTime happenedAt) {
}
