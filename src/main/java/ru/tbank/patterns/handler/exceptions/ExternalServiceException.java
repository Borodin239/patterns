package ru.tbank.patterns.handler.exceptions;

public class ExternalServiceException extends RuntimeException {

  public ExternalServiceException(String message) {
    super(message);
  }
}
