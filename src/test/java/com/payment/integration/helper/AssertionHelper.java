package com.payment.integration.helper;

import com.payment.application.controller.handler.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Helper para asserções nos testes.
 */
public class AssertionHelper {

    public static void assertNoContent(ResponseEntity<Void> response) {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }

    public static void assertBadRequest(ResponseEntity<ResponseMessage> response) {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
    }

    public static void assertForbidden(ResponseEntity<ResponseMessage> response) {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(response.getBody()).isNotNull();
    }

    public static void assertNotFound(ResponseEntity<ResponseMessage> response) {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
    }

    public static void assertUnprocessableEntity(ResponseEntity<ResponseMessage> response) {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNPROCESSABLE_ENTITY);
        assertThat(response.getBody()).isNotNull();
    }

    public static void assertBadGateway(ResponseEntity<ResponseMessage> response) {
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_GATEWAY);
        assertThat(response.getBody()).isNotNull();
    }

    public static void assertErrorCode(ResponseEntity<ResponseMessage> response, String expectedCode) {
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().errors())
                .isNotEmpty()
                .anyMatch(error -> error.code().equals(expectedCode));
    }

    public static void assertErrorMessage(ResponseEntity<ResponseMessage> response, String expectedMessage) {
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().errors())
                .isNotEmpty()
                .anyMatch(error -> error.message().contains(expectedMessage));
    }
}
