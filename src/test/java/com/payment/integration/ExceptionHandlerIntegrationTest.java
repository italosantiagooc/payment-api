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

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Exception Handler Integration Tests")
@Sql("/db/test-data.sql")
public class ExceptionHandlerIntegrationTest extends BaseIntegrationTest {

    private WireMockHelper wireMockHelper;

    @BeforeEach
    void setup() {
        wireMockHelper = new WireMockHelper(wireMockServer);
    }

    @Test
    @DisplayName("Should handle ConstraintViolationException in real scenario")
    void shouldHandleConstraintViolationException_InRealScenario() {
        TransferRequest request = new TransferRequest();
        request.setValue(null);
        request.setPayer(null);
        request.setPayee(null);

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        assertNotNull(response.getBody());
        assertFalse(response.getBody().errors().isEmpty());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "VALIDATION_ERROR".equals(error.code())));
    }

    @Test
    @DisplayName("Should handle WalletNotFoundException when wallet does not exist")
    void shouldHandleWalletNotFoundException_WhenWalletDoesNotExist() {
        wireMockHelper.stubAllServicesSuccess();

        TransferRequest request = TestDataBuilder.createTransferWithNonExistentPayer();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        assertNotNull(response);
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Should handle authorization service failure as forbidden")
    void shouldHandleAuthorizationServiceFailure_AsForbidden() {
        wireMockServer.stubFor(get(urlMatching("/api/v2/authorize.*"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Internal Server Error\"}")));

        wireMockHelper.stubNotificationSuccess();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        assertNotNull(response);
        assertEquals(403, response.getStatusCode().value()); // FORBIDDEN
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "TRANSFER_NOT_AUTHORIZED".equals(error.code())));
    }

    @Test
    @DisplayName("Should handle authorization service unavailable as forbidden")
    void shouldHandleAuthorizationServiceUnavailable_AsForbidden() {
        wireMockServer.stubFor(get(urlMatching("/api/v2/authorize.*"))
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Service Unavailable\"}")));

        wireMockHelper.stubNotificationSuccess();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        assertNotNull(response);
        assertEquals(403, response.getStatusCode().value()); // FORBIDDEN
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "TRANSFER_NOT_AUTHORIZED".equals(error.code())));
    }

    @Test
    @DisplayName("Should handle FeignException with timeout")
    void shouldHandleFeignException_WithTimeout() {
        wireMockServer.stubFor(get(urlMatching("/api/v2/authorize.*"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withFixedDelay(10000))); // Simula timeout

        wireMockHelper.stubNotificationSuccess();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        assertNotNull(response);
        assertNotNull(response.getBody());
    }

    @Test
    @DisplayName("Should handle multiple validation errors")
    void shouldHandleMultiple_ValidationErrors() {
        TransferRequest request = new TransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertBadRequest(response);
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().size() >= 3); // value, payer, payee
    }

    @Test
    @DisplayName("Should handle UserNotFoundException with proper error message")
    void shouldHandleUserNotFoundException_WithProperErrorMessage() {
        wireMockHelper.stubAllServicesSuccess();
        TransferRequest request = TestDataBuilder.createTransferWithNonExistentPayer();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertNotFound(response);
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "USER_NOT_FOUND".equals(error.code())));
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> error.message().contains("not found") || 
                                   error.message().contains("não encontrado")));
    }

    @Test
    @DisplayName("Should handle MerchantCannotTransferException with proper error message")
    void shouldHandleMerchantCannotTransferException_WithProperErrorMessage() {
        wireMockHelper.stubAllServicesSuccess();
        TransferRequest request = TestDataBuilder.createTransferWithMerchantPayer();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertUnprocessableEntity(response);
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "MERCHANT_CANNOT_TRANSFER".equals(error.code())));
    }

    @Test
    @DisplayName("Should handle InsufficientBalanceException with proper error message")
    void shouldHandleInsufficientBalanceException_WithProperErrorMessage() {
        wireMockHelper.stubAllServicesSuccess();
        TransferRequest request = TestDataBuilder.createTransferWithInsufficientBalance();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertUnprocessableEntity(response);
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "INSUFFICIENT_BALANCE".equals(error.code())));
    }

    @Test
    @DisplayName("Should handle SameUserTransferException with proper error message")
    void shouldHandleSameUserTransferException_WithProperErrorMessage() {
        wireMockHelper.stubAllServicesSuccess();
        TransferRequest request = TestDataBuilder.createTransferWithSameUser();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertUnprocessableEntity(response);
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "SAME_USER_TRANSFER".equals(error.code())));
    }

    @Test
    @DisplayName("Should handle UnauthorizedTransferException with proper status code")
    void shouldHandleUnauthorizedTransferException_WithProperStatusCode() {
        wireMockHelper.stubAuthorizationForbidden();
        wireMockHelper.stubNotificationSuccess();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        assertEquals(403, response.getStatusCode().value()); // FORBIDDEN
        assertNotNull(response.getBody());
        assertTrue(response.getBody().errors().stream()
                .anyMatch(error -> "TRANSFER_NOT_AUTHORIZED".equals(error.code())));
    }
}
