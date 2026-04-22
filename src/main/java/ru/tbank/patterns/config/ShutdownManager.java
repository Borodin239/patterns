package ru.tbank.patterns.config;

import jakarta.annotation.PreDestroy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Slf4j
@Component
public class ShutdownManager {

  private final ExecutorService executorService;

  @PreDestroy
  public void onShutdown() {
    log.info("Application is shutting down...");
    executorService.shutdown();
    try {
      if (!executorService.awaitTermination(10, TimeUnit.SECONDS)) {
        log.info("Thread pool did not terminate in the specified time. Forcing shutdown...");
        executorService.shutdownNow();
      }
      log.info("Thread pool has been shut down");
    } catch (InterruptedException e) {
      log.info("Interrupted during shutdown");
      executorService.shutdownNow();
      Thread.currentThread().interrupt();
    }
  }
}
