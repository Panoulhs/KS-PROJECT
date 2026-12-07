package gr.hua.dit.mycitygov.core.model;

/**
 * Κύκλος ζωής εγγράφου:
 * UPLOADED -> CHECKED -> (ACCEPTED | REJECTED) -> ARCHIVED -> DELETED
 */
public enum DocumentStatus {
    UPLOADED,
    CHECKED,
    ACCEPTED,
    REJECTED,
    ARCHIVED,
    DELETED;

    public boolean canMoveTo(DocumentStatus next) {
        return switch (this) {
            case UPLOADED -> next == CHECKED;
            case CHECKED -> next == ACCEPTED || next == REJECTED;
            case ACCEPTED, REJECTED -> next == ARCHIVED;
            case ARCHIVED -> next == DELETED;
            case DELETED -> false;
        };
    }
}
