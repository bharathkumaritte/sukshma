package com.sukshma.verify.model;

public enum RequestStatus {
    SUBMITTED(1, "Submitted"),
    ASSIGNED(2, "Assigned"),
    IN_PROGRESS(3, "In progress"),
    PENDING_APPROVAL(4, "Pending approval"),
    APPROVED(4, "Approved"),
    REJECTED(0, "Rejected"),
    CERTIFICATE_ISSUED(5, "Certificate issued");

    private final int step;
    private final String label;

    RequestStatus(int step, String label) { this.step = step; this.label = label; }

    public int getStep() { return step; }
    public String getLabel() { return label; }
}
