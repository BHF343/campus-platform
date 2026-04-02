package edu.campus.shared.domain;

import java.time.LocalDateTime;

public record TimeRange(LocalDateTime start, LocalDateTime end) {

    public TimeRange {
        if (start == null || end == null) {
            throw new IllegalArgumentException("time range must be complete");
        }
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("end must not be before start");
        }
    }

    public boolean contains(LocalDateTime time) {
        return (time.isEqual(start) || time.isAfter(start))
                && (time.isEqual(end) || time.isBefore(end));
    }
}
