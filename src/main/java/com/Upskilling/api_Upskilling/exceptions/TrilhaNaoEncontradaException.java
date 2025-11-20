package com.Upskilling.api_Upskilling.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//retornar 404 Not Found automaticamente
@ResponseStatus(HttpStatus.NOT_FOUND)
public class TrilhaNaoEncontradaException extends RuntimeException {

    public TrilhaNaoEncontradaException(Long id) {
        super("Trilha não encontrada com o ID: " + id);
    }

    public TrilhaNaoEncontradaException(String message) {
        super(message);
    }
}