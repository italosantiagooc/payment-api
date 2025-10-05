package com.payment.integration.helper;

import com.payment.application.controller.data.model.TransferRequest;
import java.math.BigDecimal;

/**
 * Builder para criar dados de teste.
 */
public class TestDataBuilder {

    public static TransferRequest createValidTransferRequest() {
        return createTransferRequest("100.00", 1L, 6L);
    }

    public static TransferRequest createTransferRequest(String value, Long payer, Long payee) {
        TransferRequest request = new TransferRequest();
        request.setValue(new BigDecimal(value));
        request.setPayer(payer);
        request.setPayee(payee);
        return request;
    }

    public static TransferRequest createTransferWithInsufficientBalance() {
        return createTransferRequest("9999.00", 1L, 6L);
    }

    public static TransferRequest createTransferWithMerchantPayer() {
        return createTransferRequest("100.00", 6L, 1L);
    }

    public static TransferRequest createTransferWithSameUser() {
        return createTransferRequest("100.00", 1L, 1L);
    }

    public static TransferRequest createTransferWithNonExistentPayer() {
        return createTransferRequest("100.00", 999L, 6L);
    }

    public static TransferRequest createTransferWithNonExistentPayee() {
        return createTransferRequest("100.00", 1L, 999L);
    }

    public static TransferRequest createTransferWithNullValue() {
        TransferRequest request = new TransferRequest();
        request.setPayer(1L);
        request.setPayee(6L);
        return request;
    }

    public static TransferRequest createTransferWithNullPayer() {
        TransferRequest request = new TransferRequest();
        request.setValue(new BigDecimal("100.00"));
        request.setPayee(6L);
        return request;
    }

    public static TransferRequest createTransferWithNullPayee() {
        TransferRequest request = new TransferRequest();
        request.setValue(new BigDecimal("100.00"));
        request.setPayer(1L);
        return request;
    }
}
