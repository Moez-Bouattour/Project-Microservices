package com.example.auth_service.Errors;

public class RoleInvalidException extends RuntimeException {
    public RoleInvalidException(String message) {
        super(message);
    }
}