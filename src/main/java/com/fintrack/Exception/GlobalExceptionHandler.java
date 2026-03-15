package com.fintrack.Exception;

import com.fintrack.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidation(MethodArgumentNotValidException ex){
        Map<String,String> fieldErrors=new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error->{
            String field=((FieldError) error).getField();
            fieldErrors.put(field,error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(ApiResponse.error("Validation failed",ApiResponse.ErrorDetails.builder().details(fieldErrors).build()));
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFound(ResourceNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.error(ex.getMessage(),ApiResponse.ErrorDetails.builder().code("NOT_FOUND").build()));
    }
   @ExceptionHandler(UnauthorizedException.class)
   public ResponseEntity<ApiResponse<?>> handleUnauthorized(UnauthorizedException ex){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.error(ex.getMessage(),ApiResponse.ErrorDetails.builder().code("UNAUTHORIZED").build()));
   }


}
