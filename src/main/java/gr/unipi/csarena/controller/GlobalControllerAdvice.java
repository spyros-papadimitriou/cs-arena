package gr.unipi.csarena.controller;


import gr.unipi.csarena.exception.BusinessException;
import gr.unipi.csarena.exception.TeamNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalControllerAdvice {

    @ExceptionHandler({BusinessException.class})
    public ResponseEntity<String> handleBusinessException(TeamNotFoundException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}