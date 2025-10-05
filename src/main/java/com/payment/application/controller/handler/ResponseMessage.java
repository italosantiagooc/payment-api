package com.payment.application.controller.handler;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Error response wrapper")
public record ResponseMessage(
    @Schema(description = "List of errors", required = true)
    List<ResponseError> errors
) {

}