package com.focusflow.todoapi.exception;

// Vira 404 lá no handler.
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, Object id) {
        super("%s não encontrado(a) com id=%s".formatted(resource, id));
    }
}
