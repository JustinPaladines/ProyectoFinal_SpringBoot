// Control de Errores de manera global, cuando sucede un error, se esucha aqui primero y
// se ejecutan los mensajes de error
package com.PaladinesReyes.estudiantes_api.exception;

import org.springframework.http.HttpStatus;
// Códigos HTTP (404, 400)
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
// map para crear JSON
// Se instancia con new HashMap<>().
import java.util.Map;
//map para crear JSON


//escucha TODOS los controladores de la app.
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> manejarNoEncontrado(RecursoNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of(
                        "timestamp", LocalDateTime.now(),
                        "status", 404,
                        "error", "Not Found",
                        "message", ex.getMessage()
                )
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidaciones(MethodArgumentNotValidException ex) {
        // Si alguien envía datos inválidos (@NotBlank, @Email, etc.)
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errores.put(err.getField(), err.getDefaultMessage()));

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", 400);
        body.put("error", "Bad Request");
        body.put("message", "Validación fallida");
        body.put("errors", errores);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
