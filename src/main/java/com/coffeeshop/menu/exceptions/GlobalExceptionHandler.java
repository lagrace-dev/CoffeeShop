package com.coffeeshop.menu.exceptions;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler (Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return new ResponseEntity<>("An error occurred: " + e.getMessage(),
        HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String>
     handleResourceNotFoundException(
        ResourceNotFoundException e) {
            return new ResponseEntity<>("Resource not found: " 
            + e.getMessage(),
            HttpStatus.NOT_FOUND);
}

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<String> handleBadRequestException(
        BadRequestException e) {
            return new ResponseEntity<>("Bad request: " + e.getMessage(),
            HttpStatus.BAD_REQUEST);
    }
  @ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<String> handleValidationExceptions(MethodArgumentNotValidException e) {
    // Récupération sécurisée du premier message d'erreur
    var fieldError = e.getBindingResult().getFieldError();
    String errorMessage = (fieldError != null) ? fieldError.getDefaultMessage() : "Validation error";
    
    return new ResponseEntity<>("Validation error: " + errorMessage, HttpStatus.BAD_REQUEST);
}
}
