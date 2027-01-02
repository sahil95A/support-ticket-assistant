package com.example.helpdesk.web;

import com.example.helpdesk.domain.Priority;
import com.example.helpdesk.domain.Ticket;
import com.example.helpdesk.domain.TicketStatus;
import com.example.helpdesk.service.TicketService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.helpdesk.service.TicketProcessor;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService service;
    private final TicketProcessor processor;

    public TicketController(TicketService service, TicketProcessor processor) {
        this.service = service;
        this.processor = processor;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse create(@Valid @RequestBody CreateTicketRequest request) {
        Ticket ticket = service.create(request.customerEmail(), request.subject(), request.body());
        processor.process(ticket.getId());
        return TicketResponse.from(service.get(ticket.getId()));
    }


    @GetMapping("/{id}")
    public TicketResponse get(@PathVariable Long id) {
        Ticket ticket = service.get(id);
        return TicketResponse.from(ticket);
    }

    @GetMapping
    public PageResponse<TicketResponse> list(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) Priority priority,
            @RequestParam(defaultValue = "0") @Min(0) int page) {
        PageRequest pageRequest = PageRequest.of(page, 20, Sort.by("createdAt").descending());
        return PageResponse.of(service.search(status, priority, pageRequest), TicketResponse::from);
    }
}