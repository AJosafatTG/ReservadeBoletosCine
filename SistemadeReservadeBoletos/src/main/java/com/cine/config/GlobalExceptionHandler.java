package com.cine.config;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Captura colisiones de reserva (Usuario A vs Usuario B).
     * Si el índice unique 'idx_unica_butaca_funcion' falla, enviamos un error 409.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleConcurrencyConflict(DataIntegrityViolationException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", "Conflicto de Reserva");
        body.put("message", "Uno o más asientos ya han sido seleccionados por otro usuario.");
        
        return new ResponseEntity<>(body, HttpStatus.CONFLICT); // Retorna 409 
    }

 // Este atrapa cuando envías un JSON mal formado o incompleto
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationExceptions(org.springframework.web.bind.MethodArgumentNotValidException ex) {
        return new ResponseEntity<>("Error: Faltan datos obligatorios en tu JSON (ej. idUsuario, idFuncion).", HttpStatus.BAD_REQUEST); // Retorna 400
    }
}