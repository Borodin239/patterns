package ru.tbank.patterns.service;

import java.math.BigDecimal;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import ru.tbank.patterns.handler.exceptions.ValidationException;

@Service
public class ExchangeRateService {

  @Cacheable("rates")
  public BigDecimal getRate(String currency) {
    simulateSlowCall();
    if ("USD".equals(currency)) {
      return new BigDecimal("75");
    }
    if ("CNY".equals(currency)) {
      return new BigDecimal("10.99");
    }
    if ("BYN".equals(currency)) {
      return new BigDecimal("26.68");
    }
    throw new ValidationException("Unsupported currency");
  }

  private void simulateSlowCall() {
    try {
      Thread.sleep(4000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
