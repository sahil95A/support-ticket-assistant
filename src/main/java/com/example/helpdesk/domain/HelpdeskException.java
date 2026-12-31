package com.example.helpdesk.domain;

import org.springframework.http.HttpStatus;

public abstract class HelpdeskException extends RuntimeException {
    protected HelpdeskException(String message){
        super(message);
    }

    public abstract HttpStatus status();


}
