package gr.hua.dit.mycitygov.model;

public enum RequestStatus {
    SUBMITTED,
    IN_PROGRESS,
    APPROVED,
    REJECTED;

    public boolean isFinal() {
        return this == APPROVED || this == REJECTED;
    }
}
