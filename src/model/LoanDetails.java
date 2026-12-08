package model;

import java.time.LocalDate;

public class LoanDetails {
    private LocalDate issueDate;
    private LocalDate dueDate;
    private String confirmedBy;
    private String status;

    public LoanDetails(LocalDate issueDate, LocalDate dueDate) {
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.confirmedBy = "-";
        this.status = "ACTIVE";
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getConfirmedBy() {
        return confirmedBy;
    }

    public void setConfirmedBy(String confirmedBy) {
        this.confirmedBy = confirmedBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
