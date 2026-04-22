package ru.tbank.patterns.controller.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferRequest {

  @NotBlank(message = "Sender account is required")
  private String fromAccount;

  @NotBlank(message = "Receiver account is required")
  private String toAccount;

  @NotNull(message = "Amount is required")
  @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
  private BigDecimal amount;

  @NotBlank(message = "Currency is required")
  private String currency;

  @Size(max = 140, message = "Comment is too long")
  private String comment;

  // getters/setters
}