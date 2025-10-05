package com.payment.integration.helper;

import com.github.tomakehurst.wiremock.WireMockServer;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

/**
 * Helper para configurar stubs do WireMock.
 */
public class WireMockHelper {

    private final WireMockServer wireMockServer;

    public WireMockHelper(WireMockServer wireMockServer) {
        this.wireMockServer = wireMockServer;
    }

    public void stubAuthorizationSuccess() {
        wireMockServer.stubFor(get(urlMatching("/api/v2/authorize.*"))
                .willReturn(aResponse()
                        .withStatus(200)));
    }

    public void stubAuthorizationForbidden() {
        wireMockServer.stubFor(get(urlMatching("/api/v2/authorize.*"))
                .willReturn(aResponse()
                        .withStatus(403)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Not authorized\"}")));
    }

    public void stubAuthorizationServiceUnavailable() {
        wireMockServer.stubFor(get(urlMatching("/api/v2/authorize.*"))
                .willReturn(aResponse()
                        .withStatus(503)));
    }

    public void stubNotificationSuccess() {
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(200)));
    }

    public void stubNotificationFailure() {
        wireMockServer.stubFor(post(urlMatching("/api/v1/notify.*"))
                .willReturn(aResponse()
                        .withStatus(500)));
    }

    public void stubAllServicesSuccess() {
        stubAuthorizationSuccess();
        stubNotificationSuccess();
    }

    public void verifyAuthorizationCalled() {
        wireMockServer.verify(1, getRequestedFor(urlMatching("/api/v2/authorize.*")));
    }

    public void verifyAuthorizationNotCalled() {
        wireMockServer.verify(0, getRequestedFor(urlMatching("/api/v2/authorize.*")));
    }

    public void verifyNotificationCalled() {
        wireMockServer.verify(1, postRequestedFor(urlMatching("/api/v1/notify.*")));
    }

    public void verifyNotificationNotCalled() {
        wireMockServer.verify(0, postRequestedFor(urlMatching("/api/v1/notify.*")));
    }
}
