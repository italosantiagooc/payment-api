package com.payment.application.controller.handler;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Error detail")
public record ResponseError(
    @Schema(
        description = "Error code",
        example = "INSUFFICIENT_BALANCE",
        required = true
    )
    String code,

    @Schema(
        description = "Error message",
        example = "Insufficient balance for transfer",
        required = true
    )
    String message
) {

}