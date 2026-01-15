package com.loadoptimizer.core.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderException.class)
    public ResponseEntity<Map<String,String>> handleOrderExceptions(OrderException e) {
        log.error("Too Many Orders {}", e.getMessage());

        Map<String,String> errors = new HashMap<>();
        errors.put("message", "Too Many Orders");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(NoOrdersFoundException.class)
    public ResponseEntity<Map<String,String>> handleNoOrdersFoundExceptions(NoOrdersFoundException e) {
        log.error("No Order Found in Request {}", e.getMessage());

        Map<String,String> errors = new HashMap<>();
        errors.put("message", "No Order Found in Request");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(NoFeasibleCombinationException.class)
    public ResponseEntity<Map<String,String>> handleNoFeasibleCombinationExceptions(NoFeasibleCombinationException e) {
        log.error("No feasible combination exists for the given truck capacity {}", e.getMessage());

        Map<String,String> errors = new HashMap<>();
        errors.put("message", "No feasible combination exists for the given truck capacity");

        return ResponseEntity.badRequest().body(errors);
    }

}
