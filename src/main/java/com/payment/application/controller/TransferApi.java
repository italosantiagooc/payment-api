package com.payment.application.controller;

import com.payment.application.controller.data.model.TransferRequest;
import com.payment.application.controller.handler.ResponseMessage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Transfer", description = "APIs for money transfer operations")
public interface TransferApi {

  @Operation(
      summary = "Make a transfer between users",
      description = "Transfer money from a payer (COMMON user) to a payee (COMMON or MERCHANT user). "
          + "The operation validates balance, user type, authorization from external service, and sends notification."
  )
  @ApiResponses(value = {
      @ApiResponse(
          responseCode = "204",
          description = "Transfer completed successfully (no content)"
      ),
      @ApiResponse(
          responseCode = "400",
          description = "Invalid request - Validation error",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = ResponseMessage.class),
              examples = @ExampleObject(value = """
                  {
                    "errors": [
                      {
                        "code": "VALIDATION_ERROR",
                        "message": "value must be greater than zero"
                      }
                    ]
                  }
                  """)
          )
      ),
      @ApiResponse(
          responseCode = "403",
          description = "Transfer not authorized by external service",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = ResponseMessage.class),
              examples = @ExampleObject(value = """
                  {
                    "errors": [
                      {
                        "code": "TRANSFER_NOT_AUTHORIZED",
                        "message": "Transfer not authorized by external service"
                      }
                    ]
                  }
                  """)
          )
      ),
      @ApiResponse(
          responseCode = "404",
          description = "User or Wallet not found",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = ResponseMessage.class),
              examples = @ExampleObject(value = """
                  {
                    "errors": [
                      {
                        "code": "USER_NOT_FOUND",
                        "message": "User not found for ID: 999"
                      }
                    ]
                  }
                  """)
          )
      ),
      @ApiResponse(
          responseCode = "422",
          description = "Business rule violation",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = ResponseMessage.class),
              examples = {
                  @ExampleObject(
                      name = "Insufficient Balance",
                      value = """
                          {
                            "errors": [
                              {
                                "code": "INSUFFICIENT_BALANCE",
                                "message": "Insufficient balance for transfer"
                              }
                            ]
                          }
                          """
                  ),
                  @ExampleObject(
                      name = "Merchant Cannot Transfer",
                      value = """
                          {
                            "errors": [
                              {
                                "code": "MERCHANT_CANNOT_TRANSFER",
                                "message": "Merchants cannot send money"
                              }
                            ]
                          }
                          """
                  ),
                  @ExampleObject(
                      name = "Same User Transfer",
                      value = """
                          {
                            "errors": [
                              {
                                "code": "SAME_USER_TRANSFER",
                                "message": "Payer and payee must be different users"
                              }
                            ]
                          }
                          """
                  )
              }
          )
      ),
      @ApiResponse(
          responseCode = "502",
          description = "Integration error with external service",
          content = @Content(
              mediaType = "application/json",
              schema = @Schema(implementation = ResponseMessage.class),
              examples = @ExampleObject(value = """
                  {
                    "errors": [
                      {
                        "code": "INTEGRATION_ERROR",
                        "message": "Integration error"
                      }
                    ]
                  }
                  """)
          )
      )
  })
  void makeTransfer(@Valid @RequestBody TransferRequest request);
}