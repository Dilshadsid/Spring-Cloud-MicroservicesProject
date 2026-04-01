package com.cardsPayment.mapper;

import org.springframework.stereotype.Component;

import com.cardsPayment.dto.CardRequestDto;
import com.cardsPayment.dto.CardResponseDto;
import com.cardsPayment.entity.Card;
@Component
public class CardMapper {

    public static Card toEntity(CardRequestDto dto) {
        Card card = new Card();
        card.setCustomerId(dto.getCustomerId());
        card.setCardNumber(dto.getCardNumber());
        card.setCardType(dto.getCardType());
        card.setTotalLimit(dto.getTotalLimit());
        card.setAmountUsed(0.0);
        card.setAvailableAmount(dto.getTotalLimit());
        card.setStatus("ACTIVE");
        return card;
    }

    public static CardResponseDto toDto(Card card) {
        CardResponseDto dto = new CardResponseDto();
        dto.setCardId(card.getCardId());
        dto.setCustomerId(card.getCustomerId());
        dto.setCardNumber(card.getCardNumber());
        dto.setCardType(card.getCardType());
        dto.setTotalLimit(card.getTotalLimit());
        dto.setAmountUsed(card.getAmountUsed());
        dto.setAvailableAmount(card.getAvailableAmount());
        dto.setStatus(card.getStatus());
        dto.setCreatedAt(card.getCreatedAt());
        dto.setUpdatedAt(card.getUpdatedAt());
        return dto;
    }
}
