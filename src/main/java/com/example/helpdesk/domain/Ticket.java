package com.example.helpdesk.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

@Entity
@Getter
@Table(name = "tickets")
public class Ticket extends BaseEntity {
    private String customerEmail;
    private String subject;
    private String body;
    @Enumerated(EnumType.STRING)
    private Category category;
    @Enumerated(EnumType.STRING)
    private Priority priority;
    @Enumerated(EnumType.STRING)
    private TicketStatus status;
    @Version
    private long version;

    protected Ticket() {
    }   // JPA needs this

    private Ticket(Builder b) {
        this.customerEmail = Objects.requireNonNull(b.customerEmail, "customerEmail");
        this.subject = Objects.requireNonNull(b.subject, "subject");
        this.body = Objects.requireNonNull(b.body, "body");
        this.status = TicketStatus.NEW;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void moveTo(TicketStatus target) {
        if (!status.canMoveTo(target)) {
            throw new InvalidStatusException(status, target);
        }
        this.status = target;
    }

    public static final class Builder {
        private String customerEmail;
        private String subject;
        private String body;

        public Builder customerEmail(String value) {
            this.customerEmail = value;
            return this;
        }

        public Builder subject(String value) {
            this.subject = value;
            return this;
        }

        public Builder body(String value) {
            this.body = value;
            return this;
        }

        public Ticket build() {
            return new Ticket(this);
        }
    }

    public void classify(Category category, Priority priority) {
        this.category = category;
        this.priority = priority;
    }
}

