package ru.tbank.patterns.handler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.tbank.patterns.handler.exceptions.ExternalServiceException;
import ru.tbank.patterns.handler.exceptions.InsufficientFundsException;
import ru.tbank.patterns.handler.exceptions.ValidationException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, Object>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
    List<String> errors = ex.getBindingResult()
        .getFieldErrors()
        .stream()
        .map(err -> err.getField() + ": " + err.getDefaultMessage())
        .toList();

    Map<String, Object> body = new HashMap<>();
    body.put("code", "VALIDATION_ERROR");
    body.put("errors", errors);

    return ResponseEntity.badRequest().body(body);
  }

  @ExceptionHandler(ValidationException.class)
  public ResponseEntity<Map<String, Object>> handleValidation(ValidationException ex) {
    return ResponseEntity.badRequest().body(Map.of(
        "code", "BUSINESS_VALIDATION_ERROR",
        "message", ex.getMessage()
    ));
  }

  @ExceptionHandler(InsufficientFundsException.class)
  public ResponseEntity<Map<String, Object>> handleInsufficientFunds(InsufficientFundsException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
        "code", "INSUFFICIENT_FUNDS",
        "message", ex.getMessage()
    ));
  }

  @ExceptionHandler(ExternalServiceException.class)
  public ResponseEntity<Map<String, Object>> handleExternal(ExternalServiceException ex) {
    return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
        "code", "EXTERNAL_SERVICE_UNAVAILABLE",
        "message", ex.getMessage()
    ));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {
    log.error("Unexpected error", ex);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
        "code", "INTERNAL_ERROR",
        "message", "Unexpected server error"
    ));
  }
}
