package com.example.auth_service.Errors;

import java.util.Map;

public class InvalidRegistrationException extends RuntimeException {

    private Map<String, String> errors;

    public InvalidRegistrationException(Map<String, String> errors) {
        super("Validation failed");
        this.errors = errors;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}