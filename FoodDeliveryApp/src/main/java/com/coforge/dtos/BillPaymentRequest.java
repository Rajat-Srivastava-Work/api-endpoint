package com.coforge.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BillPaymentRequest {

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;
}
