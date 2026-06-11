package com.oficina.bicicletas.exception;

/**
 * Lancada quando um registro nao e encontrado (vira HTTP 404).
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
