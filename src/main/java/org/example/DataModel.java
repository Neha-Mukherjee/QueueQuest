package org.example;

import java.time.LocalDateTime;

public class DataModel {
    private String ticketId;
    private String title;
    private LocalDateTime createdAt;
    private String asignee;
    private LocalDateTime resolvedAt;

    public DataModel(String ticketId, String title, LocalDateTime createdAt, String asignee, LocalDateTime resolvedAt) {
        this.ticketId = ticketId;
        this.title = title;
        this.createdAt = createdAt;
        this.asignee = asignee;
        this.resolvedAt = resolvedAt;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getAsignee() {
        return asignee;
    }

    public void setAsignee(String asignee) {
        this.asignee = asignee;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
