package edu.campus.announcement.domain;

public enum AudienceScope {
    ALL("全校可见"),
    STUDENT("仅学生可见"),
    TEACHER("仅教师可见");

    private final String label;

    AudienceScope(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
