package ru.tbank.patterns.service;

import org.springframework.stereotype.Service;

@Service
public class ClientService {
  public String getClientInfo(String clientId) {
    sleep();
    return "Petrov Ivan";
  }

  private void sleep() {
    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
