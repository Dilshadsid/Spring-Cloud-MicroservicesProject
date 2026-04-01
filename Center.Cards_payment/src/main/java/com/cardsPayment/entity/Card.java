package com.cardsPayment.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Card extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false, unique = true)
    private String cardNumber;

    @Column(nullable = false)
    private String cardType; // CREDIT / DEBIT

    @Column(nullable = false)
    private Double totalLimit;

    @Column(nullable = false)
    private Double amountUsed;

    @Column(nullable = false)
    private Double availableAmount;

    @Column(nullable = false)
    private String status; // ACTIVE / BLOCKED
}

