package com.oficina.bicicletas.exception;

/**
 * Lancada quando uma regra de negocio e violada (vira HTTP 400).
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
