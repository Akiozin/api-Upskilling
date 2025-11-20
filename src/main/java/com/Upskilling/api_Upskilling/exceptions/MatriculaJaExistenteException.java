package com.Upskilling.api_Upskilling.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT) // 409 Conflict
public class MatriculaJaExistenteException extends RuntimeException {

    public MatriculaJaExistenteException(String message) {
        super(message);
    }
}