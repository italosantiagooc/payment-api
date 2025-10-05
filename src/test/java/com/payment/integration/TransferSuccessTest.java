package com.payment.integration;

import com.payment.application.controller.data.model.TransferRequest;
import com.payment.integration.config.BaseIntegrationTest;
import com.payment.integration.helper.AssertionHelper;
import com.payment.integration.helper.TestDataBuilder;
import com.payment.integration.helper.WireMockHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.jdbc.Sql;

@DisplayName("Transfer Success Scenarios")
@Sql("/db/test-data.sql")
public class TransferSuccessTest extends BaseIntegrationTest {

    private WireMockHelper wireMockHelper;

    @BeforeEach
    void setup() {
        wireMockHelper = new WireMockHelper(wireMockServer);
        wireMockHelper.stubAllServicesSuccess();
    }

    @Test
    @DisplayName("Should transfer successfully from common user to merchant")
    void shouldTransferSuccessfully_FromCommonToMerchant() {
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should transfer successfully between common users")
    void shouldTransferSuccessfully_BetweenCommonUsers() {
        TransferRequest request = TestDataBuilder.createTransferRequest("50.00", 1L, 2L);

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should transfer minimum amount successfully")
    void shouldTransferMinimumAmount_Successfully() {
        TransferRequest request = TestDataBuilder.createTransferRequest("0.01", 1L, 6L);

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should transfer high amount successfully when sufficient balance")
    void shouldTransferHighAmount_WhenSufficientBalance() {
        TransferRequest request = TestDataBuilder.createTransferRequest("999.00", 1L, 6L);

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should process transfer even with notification failure")
    void shouldProcessTransfer_EvenWithNotificationFailure() {
        wireMockHelper.stubNotificationFailure();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }
}
