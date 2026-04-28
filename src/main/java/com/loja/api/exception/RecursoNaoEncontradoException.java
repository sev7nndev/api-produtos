package com.loja.api.exception;

/**
 * Exceção personalizada para quando um recurso (produto) não é encontrado.
 */
public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String message) {
        super(message);
    }
}
