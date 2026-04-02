package edu.campus.shared.domain;

import java.util.Objects;

public record BaseId(String value) {

    public BaseId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
    }

    @Override
    public String toString() {
        return value;
    }
}
