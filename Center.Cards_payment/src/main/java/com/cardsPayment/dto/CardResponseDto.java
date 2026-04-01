package com.cardsPayment.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CardResponseDto {

    private Long cardId;
    private Long customerId;
    private String cardNumber;
    private String cardType;
    private Double totalLimit;
    private Double amountUsed;
    private Double availableAmount;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
