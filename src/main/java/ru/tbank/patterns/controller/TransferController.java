package ru.tbank.patterns.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.tbank.patterns.controller.dto.TransferRequest;
import ru.tbank.patterns.controller.dto.TransferResponse;
import ru.tbank.patterns.service.TransferCheckService;
import ru.tbank.patterns.service.TransferService;

@RestController
@AllArgsConstructor
@RequestMapping("/api/transfers")
public class TransferController {

  private final TransferService transferService;
  private final TransferCheckService transferCheckService;

  @PostMapping
  public TransferResponse transfer(@Valid @RequestBody TransferRequest request) {
    transferCheckService.checkTransfer(request.getFromAccount(), request.getCurrency());
    return transferService.transfer(request);
  }

  @PostMapping("/fast")
  public TransferResponse transferFast(@Valid @RequestBody TransferRequest request) {
    transferCheckService.checkTransferFast(request.getFromAccount(), request.getCurrency());
    return transferService.transfer(request);
  }
}
