package org.example;

import java.time.LocalDateTime;

public class Ticket {
    private final String ticketId;
    private final String title;

    private Department dept;
    private Severity severity;

    private LocalDateTime createdAt;

    private Status status;
    private String assignee;
    private LocalDateTime resolvedAt;


    public Ticket(String ticketId, String title, Department dept, Severity severity, LocalDateTime createdAt, Status status, String assignee, LocalDateTime resolvedAt) {
        this.ticketId = ticketId;
        this.title = title;
        this.dept = dept;
        this.severity = severity;
        this.createdAt = createdAt;
        this.status = status;
        this.assignee = assignee;
        this.resolvedAt = resolvedAt;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getTitle() {
        return title;
    }

    public Department getDept() {
        return dept;
    }

    public Severity getSeverity() {
        return severity;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Status getStatus() {
        return status;
    }

    public String getAssignee() {
        return assignee;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setDept(Department dept) {
        this.dept = dept;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
