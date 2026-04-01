package com.cardsPayment.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CardRequestDto {

    @NotNull
    private Long customerId;

    @NotBlank
    @Pattern(regexp = "\\d{16}", message = "Card number must be 16 digits")
    private String cardNumber;

    @NotBlank
    private String cardType;

    @Positive
    private Double totalLimit;
}
