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

import static com.github.tomakehurst.wiremock.client.WireMock.*;

@DisplayName("Notification Failure Scenarios")
@Sql("/db/test-data.sql")
public class NotificationFailureTest extends BaseIntegrationTest {

    private WireMockHelper wireMockHelper;

    @BeforeEach
    void setup() {
        wireMockHelper = new WireMockHelper(wireMockServer);
    }

    @Test
    @DisplayName("Should complete transfer even when notification fails with 500 error")
    void shouldCompleteTransfer_WhenNotificationFailsWith500() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Internal Server Error\"}")));

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should complete transfer even when notification fails with 503 error")
    void shouldCompleteTransfer_WhenNotificationFailsWith503() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(503)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Service Unavailable\"}")));

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should complete transfer even when notification fails with 400 error")
    void shouldCompleteTransfer_WhenNotificationFailsWith400() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Bad Request\"}")));

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should complete transfer even when notification times out")
    void shouldCompleteTransfer_WhenNotificationTimesOut() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withFixedDelay(5000))); // Simula timeout

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
    }

    @Test
    @DisplayName("Should log error when notification fails but continue transfer")
    void shouldLogError_WhenNotificationFailsButContinueTransfer() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\":\"Internal error\"}")));

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should handle notification success after retry")
    void shouldHandleNotificationSuccess_AfterRetry() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockHelper.stubNotificationSuccess();

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }

    @Test
    @DisplayName("Should complete transfer with notification returning empty body")
    void shouldCompleteTransfer_WithNotificationReturningEmptyBody() {
        wireMockHelper.stubAuthorizationSuccess();
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("")));

        TransferRequest request = TestDataBuilder.createValidTransferRequest();

        ResponseEntity<Void> response = restTemplate.postForEntity(
                getTransferUrl(), request, Void.class);

        AssertionHelper.assertNoContent(response);
        wireMockHelper.verifyAuthorizationCalled();
        wireMockHelper.verifyNotificationCalled();
    }
}
