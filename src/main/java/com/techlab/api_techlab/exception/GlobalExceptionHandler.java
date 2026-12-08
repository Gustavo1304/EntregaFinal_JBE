package com.techlab.api_techlab.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 

public class GlobalExceptionHandler {
    @ExceptionHandler (TerapiaNoEncontradoException.class)
    public ResponseEntity<String> manejarNoEncontrado(TerapiaNoEncontradoException e) {
        System.out.println(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler (StockInsuficienteException.class)
    public ResponseEntity<String>manejarStock(StockInsuficienteException e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

    @ExceptionHandler (TerapiaDuplicadaException.class)
    public ResponseEntity<String> manejarDuplicado(TerapiaDuplicadaException e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }

}
