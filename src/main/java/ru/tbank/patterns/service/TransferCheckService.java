package ru.tbank.patterns.service;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransferCheckService {

  private final Executor executor = Executors.newFixedThreadPool(3);
  private final ClientService clientService;
  private final LimitService limitService;
  private final ExchangeRateService exchangeRateService;

  public void checkTransferFast(String clientId, String currency) {
    CompletableFuture<String> clientFuture =
        CompletableFuture.supplyAsync(() -> clientService.getClientInfo(clientId));

    CompletableFuture<BigDecimal> limitFuture =
        CompletableFuture.supplyAsync(() -> limitService.getLimit(clientId));

    CompletableFuture<BigDecimal> rateFuture =
        CompletableFuture.supplyAsync(() -> exchangeRateService.getRate(currency));

    CompletableFuture.allOf(clientFuture, limitFuture, rateFuture).join();

    logTransfer(clientFuture.join(), limitFuture.join(), rateFuture.join());
  }

  public void checkTransfer(String clientId, String currency) {
    String clientInfo = clientService.getClientInfo(clientId);
    BigDecimal limit = limitService.getLimit(clientId);
    BigDecimal rate = exchangeRateService.getRate(currency);

    logTransfer(clientInfo, limit, rate);
    // По-хорошему дальше как-то переиспользуем в приложении
  }

  private void logTransfer(String clientInfo, BigDecimal limit, BigDecimal rate) {
    log.info("Transfer check completed:");
    log.info("Client info: {}", clientInfo);
    log.info("Transfer limit: {}", limit);
    log.info("Exchange rate: {}", rate);
  }
}