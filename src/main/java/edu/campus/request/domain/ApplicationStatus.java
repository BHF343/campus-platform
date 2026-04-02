package edu.campus.request.domain;

import java.util.EnumSet;
import java.util.Set;

public enum ApplicationStatus {
    DRAFT,
    SUBMITTED,
    PROCESSING,
    RETURNED,
    APPROVED;

    public boolean canTransitTo(ApplicationStatus target) {
        return allowedTargets().contains(target);
    }

    private Set<ApplicationStatus> allowedTargets() {
        return switch (this) {
            case DRAFT -> EnumSet.of(SUBMITTED);
            case SUBMITTED -> EnumSet.of(PROCESSING);
            case PROCESSING -> EnumSet.of(RETURNED, APPROVED);
            case RETURNED -> EnumSet.of(SUBMITTED);
            case APPROVED -> EnumSet.noneOf(ApplicationStatus.class);
        };
    }
}
