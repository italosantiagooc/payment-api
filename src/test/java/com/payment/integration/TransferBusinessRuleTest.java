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

@DisplayName("Transfer Business Rule Scenarios")
@Sql("/db/test-data.sql")
public class TransferBusinessRuleTest extends BaseIntegrationTest {

    private WireMockHelper wireMockHelper;

    @BeforeEach
    void setup() {
        wireMockHelper = new WireMockHelper(wireMockServer);
        wireMockHelper.stubAllServicesSuccess();
    }

    @Test
    @DisplayName("Should return 422 when balance is insufficient")
    void shouldReturnUnprocessableEntity_WhenInsufficientBalance() {
        TransferRequest request = TestDataBuilder.createTransferWithInsufficientBalance();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertUnprocessableEntity(response);
        AssertionHelper.assertErrorCode(response, "INSUFFICIENT_BALANCE");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 422 when merchant tries to transfer")
    void shouldReturnUnprocessableEntity_WhenMerchantTriesToTransfer() {
        TransferRequest request = TestDataBuilder.createTransferWithMerchantPayer();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertUnprocessableEntity(response);
        AssertionHelper.assertErrorCode(response, "MERCHANT_CANNOT_TRANSFER");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 422 when user tries to transfer to themselves")
    void shouldReturnUnprocessableEntity_WhenSameUserTransfer() {
        TransferRequest request = TestDataBuilder.createTransferWithSameUser();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertUnprocessableEntity(response);
        AssertionHelper.assertErrorCode(response, "SAME_USER_TRANSFER");
        wireMockHelper.verifyAuthorizationCalled();
    }

    @Test
    @DisplayName("Should return 404 when payer is not found")
    void shouldReturnNotFound_WhenPayerNotFound() {
        TransferRequest request = TestDataBuilder.createTransferWithNonExistentPayer();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertNotFound(response);
        AssertionHelper.assertErrorCode(response, "USER_NOT_FOUND");
        wireMockHelper.verifyAuthorizationNotCalled();
    }

    @Test
    @DisplayName("Should return 404 when payee is not found")
    void shouldReturnNotFound_WhenPayeeNotFound() {
        TransferRequest request = TestDataBuilder.createTransferWithNonExistentPayee();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertNotFound(response);
        AssertionHelper.assertErrorCode(response, "USER_NOT_FOUND");
        wireMockHelper.verifyAuthorizationNotCalled();
    }
}
