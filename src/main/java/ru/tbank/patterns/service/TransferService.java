package ru.tbank.patterns.service;

import jakarta.validation.ValidationException;
import org.springframework.stereotype.Service;
import ru.tbank.patterns.controller.dto.TransferRequest;
import ru.tbank.patterns.controller.dto.TransferResponse;

@Service
public class TransferService {

  public TransferResponse transfer(TransferRequest request) {
    if (request.getFromAccount().equals(request.getToAccount())) {
      throw new ValidationException("Sender and receiver accounts must be different");
    }

    // Дальше бизнес-логика
    return new TransferResponse("OK");
  }
}
