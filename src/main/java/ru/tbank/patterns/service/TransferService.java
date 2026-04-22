package ru.tbank.patterns.service;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import ru.tbank.patterns.controller.dto.TransferRequest;
import ru.tbank.patterns.controller.dto.TransferResponse;
import ru.tbank.patterns.handler.exceptions.InsufficientFundsException;

@Service
public class TransferService {

  public TransferResponse transfer(TransferRequest request) {
    BigDecimal balance = getBalance(request.getFromAccount());

    if (balance.compareTo(request.getAmount()) < 0) {
      throw new InsufficientFundsException("Not enough money on account");
    }

    return new TransferResponse("OK");
  }

  private BigDecimal getBalance(String account) {
    // Пусть здесь будет логика работы с получением баланса
    return BigDecimal.valueOf(1000);
  }
}
