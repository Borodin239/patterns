package ru.tbank.patterns.controller;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.tbank.patterns.service.ExchangeRateService;

@RestController
@AllArgsConstructor
@RequestMapping("/api/exchange")
public class ExchangeRateController {

  private final ExchangeRateService exchangeRateService;

  @GetMapping("/{currency}")
  public ResponseEntity<BigDecimal> getExchangeRate(@PathVariable String currency) {
    BigDecimal response = exchangeRateService.getRate(currency);
    return ResponseEntity.ok(response);
  }

}
