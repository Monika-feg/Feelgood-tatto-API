package com.feelgoodink.feelgoodink.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TimeSlot {
    NINE_AM("09:00"),
    ONE_THIRTY_PM("13:30");

    private final String label;

    TimeSlot(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }

    @JsonCreator
    public static TimeSlot fromLabel(String label) {
        for (TimeSlot slot : TimeSlot.values()) {
            if (slot.label.equals(label)) {
                return slot;
            }
        }
        throw new IllegalArgumentException("Ogiltig tid: " + label);
    }

}
