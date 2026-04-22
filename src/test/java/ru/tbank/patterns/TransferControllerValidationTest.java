package ru.tbank.patterns;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import ru.tbank.patterns.controller.TransferController;
import ru.tbank.patterns.controller.dto.TransferRequest;
import ru.tbank.patterns.controller.dto.TransferResponse;
import ru.tbank.patterns.handler.GlobalExceptionHandler;
import ru.tbank.patterns.service.TransferService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransferController.class)
@Import(GlobalExceptionHandler.class)
class TransferControllerValidationTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private TransferService transferService;

  @Test
  @DisplayName("Должен вернуть 200 OK для валидного запроса")
  void shouldReturnOkForValidRequest() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setFromAccount("40817810000000000234");
    request.setToAccount("[PaymentAccount1]");
    request.setAmount(new BigDecimal("150.50"));
    request.setCurrency("RUB");
    request.setComment("Test transfer");

    given(transferService.transfer(any()))
        .willReturn(new TransferResponse("OK"));

    mockMvc.perform(post("/api/transfers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.status").value("OK"));
  }

  @Test
  @DisplayName("Должен вернуть 400, если отсутствует fromAccount")
  void shouldReturnBadRequestWhenFromAccountIsBlank() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setFromAccount("");
    request.setToAccount("[PaymentAccount1]");
    request.setAmount(new BigDecimal("150.50"));
    request.setCurrency("RUB");
    request.setComment("Test transfer");

    mockMvc.perform(post("/api/transfers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
        .andExpect(jsonPath("$.errors", hasItem("fromAccount: Sender account is required")));
  }

  @Test
  @DisplayName("Должен вернуть 400, если amount отсутствует")
  void shouldReturnBadRequestWhenAmountIsNull() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setFromAccount("40817810000000000234");
    request.setToAccount("[PaymentAccount1]");
    request.setAmount(null);
    request.setCurrency("RUB");
    request.setComment("Test transfer");

    mockMvc.perform(post("/api/transfers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
        .andExpect(jsonPath("$.errors", hasItem("amount: Amount is required")));
  }

  @Test
  @DisplayName("Должен вернуть 400, если amount меньше минимального значения")
  void shouldReturnBadRequestWhenAmountIsTooSmall() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setFromAccount("40817810000000000234");
    request.setToAccount("[PaymentAccount1]");
    request.setAmount(new BigDecimal("0.00"));
    request.setCurrency("RUB");
    request.setComment("Test transfer");

    mockMvc.perform(post("/api/transfers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
        .andExpect(jsonPath("$.errors", hasItem("amount: Amount must be greater than 0")));
  }

  @Test
  @DisplayName("Должен вернуть 400, если currency пустая")
  void shouldReturnBadRequestWhenCurrencyIsBlank() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setFromAccount("40817810000000000234");
    request.setToAccount("[PaymentAccount1]");
    request.setAmount(new BigDecimal("100.00"));
    request.setCurrency("");
    request.setComment("Test transfer");

    mockMvc.perform(post("/api/transfers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
        .andExpect(jsonPath("$.errors", hasItem("currency: Currency is required")));
  }

  @Test
  @DisplayName("Должен вернуть 400, если comment слишком длинный")
  void shouldReturnBadRequestWhenCommentIsTooLong() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setFromAccount("40817810000000000234");
    request.setToAccount("[PaymentAccount1]");
    request.setAmount(new BigDecimal("100.00"));
    request.setCurrency("RUB");
    request.setComment("a".repeat(141));

    mockMvc.perform(post("/api/transfers")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
        .andExpect(jsonPath("$.errors", hasItem("comment: Comment is too long")));
  }
}
