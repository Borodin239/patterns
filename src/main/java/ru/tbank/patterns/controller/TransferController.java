package ru.tbank.patterns.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.tbank.patterns.controller.dto.TransferRequest;
import ru.tbank.patterns.controller.dto.TransferResponse;
import ru.tbank.patterns.service.TransferService;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

  private final TransferService transferService;

  public TransferController(TransferService transferService) {
    this.transferService = transferService;
  }

  @PostMapping
  public TransferResponse transfer(@Valid @RequestBody TransferRequest request) {
    return transferService.transfer(request);
  }
}
