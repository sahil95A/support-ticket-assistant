package com.example.helpdesk.repositories;

import com.example.helpdesk.domain.Priority;
import com.example.helpdesk.domain.Ticket;
import com.example.helpdesk.domain.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Query("""
            select t from Ticket t
            where (:status is null or t.status = :status)
            and (:priority is null or t.priority = :priority)
            """)
    Page<Ticket> search(TicketStatus status, Priority priority, Pageable page);
}