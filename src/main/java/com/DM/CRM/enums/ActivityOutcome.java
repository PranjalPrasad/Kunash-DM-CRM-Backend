package com.DM.CRM.enums;

/**
 * Result of a call, message or meeting. NO_ANSWER and NOT_REACHABLE are unanswered attempts.
 */
public enum ActivityOutcome {

    CONNECTED("Connected", false),
    NO_ANSWER("No answer", true),
    NOT_REACHABLE("Not reachable", true),
    INTERESTED("Interested", false),
    NOT_INTERESTED("Not interested", false),
    CALL_BACK_LATER("Call back later", false);

    private final String label;
    private final boolean unanswered;

    ActivityOutcome(String label, boolean unanswered) {
        this.label = label;
        this.unanswered = unanswered;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    /** True when the lead did not answer. Such attempts are counted and limited. */
    public boolean isUnanswered() {
        return unanswered;
    }

    public static ActivityOutcome fromLabel(String label) {
        for (ActivityOutcome value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ActivityOutcome: " + label);
    }
}
