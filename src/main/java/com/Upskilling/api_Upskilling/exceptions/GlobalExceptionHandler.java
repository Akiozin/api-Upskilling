package com.Upskilling.api_Upskilling.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Captura erros de validação (ex: @NotBlank, @Email)
     * e retorna um 400 (Bad Request) com os campos e as mensagens.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return errors;
    }

    /**
     * Captura a exceção customizada de Trilha (404 Not Found)
     */
    @ExceptionHandler(TrilhaNaoEncontradaException.class)
    public ResponseEntity<String> handleTrilhaNaoEncontrada(TrilhaNaoEncontradaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    /**
     * Captura a exceção customizada de Usuário (404 Not Found)
     */
    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<String> handleUsuarioNaoEncontrado(UsuarioNaoEncontradoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    /**
     * Captura a exceção de matrícula não encontrada (404 Not Found)
     */
    @ExceptionHandler(MatriculaNaoEncontradaException.class)
    public ResponseEntity<String> handleMatriculaNaoEncontrada(MatriculaNaoEncontradaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    /**
     * Captura a exceção de matrícula duplicada (409 Conflict)
     */
    @ExceptionHandler(MatriculaJaExistenteException.class)
    public ResponseEntity<String> handleMatriculaJaExistente(MatriculaJaExistenteException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
    }
}