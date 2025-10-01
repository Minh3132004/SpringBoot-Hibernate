package com.example.ThucHanhRestController.KiemTraBangPostMan.exception;

import com.example.ThucHanhRestController.KiemTraBangPostMan.model.ErrorRespond;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<ErrorRespond> batLoi(RuntimeException ex){
        ErrorRespond errorRespond = new ErrorRespond(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorRespond);
    }
}
