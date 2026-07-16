package com.hotelreservation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentRequest {

    @NotNull(message = "Booking id is required")
    private Long bookingId;

    @NotBlank(message = "Payment method is required")
    private String method; // CARD, UPI, NET_BANKING

    // Mock card / UPI fields - never store real card numbers in production, this is a simulated gateway
    private String cardNumber;
    private String upiId;
}
