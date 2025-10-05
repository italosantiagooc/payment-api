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


@DisplayName("Transfer Authorization Failure Scenarios")
@Sql("/db/test-data.sql")
public class TransferAuthorizationFailureTest extends BaseIntegrationTest {

    private WireMockHelper wireMockHelper;

    @BeforeEach
    void setup() {
        wireMockHelper = new WireMockHelper(wireMockServer);
    }

    @Test
    @DisplayName("Should return 403 when external authorization rejects")
    void shouldReturnForbidden_WhenAuthorizationRejects() {
        wireMockHelper.stubAuthorizationForbidden();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertForbidden(response);
        AssertionHelper.assertErrorCode(response, "TRANSFER_NOT_AUTHORIZED");
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationNotCalled();
    }

    @Test
    @DisplayName("Should return 403 when authorization service is unavailable")
    void shouldReturnForbidden_WhenAuthorizationServiceUnavailable() {
        wireMockHelper.stubAuthorizationServiceUnavailable();
        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<ResponseMessage> response = restTemplate.postForEntity(
                getTransferUrl(), request, ResponseMessage.class);

        AssertionHelper.assertForbidden(response);
        AssertionHelper.assertErrorCode(response, "TRANSFER_NOT_AUTHORIZED");
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationNotCalled();
    }
}
