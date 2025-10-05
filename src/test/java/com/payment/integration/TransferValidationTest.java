package com.payment.integration;

import com.payment.application.controller.data.model.TransferRequest;
import com.payment.application.controller.handler.ResponseMessage;
import com.payment.integration.config.BaseIntegrationTest;
import com.payment.integration.helper.AssertionHelper;
import com.payment.integration.helper.TestDataBuilder;
import com.payment.integration.helper.WireMockHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.jdbc.Sql;

import java.math.BigDecimal;

@DisplayName("Transfer Validation Scenarios")
@Sql("/db/test-data.sql")
public class TransferValidationTest extends BaseIntegrationTest {

    private WireMockHelper wireMockHelper;

    @BeforeEach
    void setup() {
        wireMockHelper = new WireMockHelper(wireMockServer);
        wireMockHelper.stubAllServicesSuccess();
    }

    @Test
    @DisplayName("Should return 400 when value is null")
    void shouldReturnBadRequest_WhenValueIsNull() {
        TransferRequest request = TestDataBuilder.createTransferWithNullValue();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        AssertionHelper.assertErrorCode(response, "VALIDATION_ERROR");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 400 when payer is null")
    void shouldReturnBadRequest_WhenPayerIsNull() {
        TransferRequest request = TestDataBuilder.createTransferWithNullPayer();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        AssertionHelper.assertErrorCode(response, "VALIDATION_ERROR");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 400 when payee is null")
    void shouldReturnBadRequest_WhenPayeeIsNull() {
        TransferRequest request = TestDataBuilder.createTransferWithNullPayee();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        AssertionHelper.assertErrorCode(response, "VALIDATION_ERROR");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 400 when value is zero")
    void shouldReturnBadRequest_WhenValueIsZero() {
        TransferRequest request = new TransferRequest();
        request.setValue(BigDecimal.ZERO);
        request.setPayer(1L);
        request.setPayee(6L);

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        AssertionHelper.assertErrorCode(response, "VALIDATION_ERROR");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 400 when value is negative")
    void shouldReturnBadRequest_WhenValueIsNegative() {
        TransferRequest request = new TransferRequest();
        request.setValue(new BigDecimal("-10.00"));
        request.setPayer(1L);
        request.setPayee(6L);

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        AssertionHelper.assertErrorCode(response, "VALIDATION_ERROR");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 400 when all fields are null")
    void shouldReturnBadRequest_WhenAllFieldsAreNull() {
        TransferRequest request = new TransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        AssertionHelper.assertErrorCode(response, "VALIDATION_ERROR");
        wireMockHelper.verifyAuthorizationNotCalled();
    }
}
