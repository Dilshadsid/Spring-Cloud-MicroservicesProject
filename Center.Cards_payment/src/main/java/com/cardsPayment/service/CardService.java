package com.cardsPayment.service;

import com.cardsPayment.dto.CardRequestDto;
import com.cardsPayment.dto.CardResponseDto;

public interface CardService {
    CardResponseDto createCard(CardRequestDto dto);
    CardResponseDto getCardByNumber(String cardNumber);
    CardResponseDto updateCard(String cardNumber, CardRequestDto dto);

    void deleteCard(String cardNumber);
}