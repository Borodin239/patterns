package ru.tbank.patterns.service;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class LimitService {
  public BigDecimal getLimit(String clientId) {
    sleep();
    return new BigDecimal(1000000);
  }

  private void sleep() {
    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
