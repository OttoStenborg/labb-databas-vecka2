package se.iths.otto.app.model;

import java.time.LocalDate;

public class KeyCard {
    private int keycardId;
    private String keycardNumber;
    private LocalDate issueDate;
    private LocalDate expiryDate;

    public KeyCard(int keycardId, String keycardNumber, LocalDate issueDate, LocalDate expiryDate) {
        this.keycardId = keycardId;
        this.keycardNumber = keycardNumber;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
    }

    public int getKeycardId() {
        return keycardId;
    }

    public String getKeycardNumber() {
        return keycardNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }
}
