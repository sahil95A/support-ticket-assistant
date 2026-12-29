package com.example.helpdesk.domain;

public abstract class HelpdeskException extends RuntimeException {
    protected HelpdeskException(String message){
        super(message);
    }
}
