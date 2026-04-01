package com.cardsPayment.service;

import org.springframework.stereotype.Service;

import com.cardsPayment.dto.CardRequestDto;
import com.cardsPayment.dto.CardResponseDto;
import com.cardsPayment.entity.Card;
import com.cardsPayment.exception.CardNotFoundException;
import com.cardsPayment.mapper.CardMapper;
import com.cardsPayment.repo.CardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

	private final CardRepository cardRepository;
	private final CardMapper cardMapper;

	@Override
	public CardResponseDto createCard(CardRequestDto dto) {
		Card card = CardMapper.toEntity(dto);
		return CardMapper.toDto(cardRepository.save(card));
	}

	@Override
	public CardResponseDto getCardByNumber(String cardNumber) {
		Card card = cardRepository.findByCardNumber(cardNumber)
				.orElseThrow(() -> new CardNotFoundException("Card not found"));
		return CardMapper.toDto(card);
	}

	@Override
	public void deleteCard(String cardNumber) {

		Card card = cardRepository.findByCardNumber(cardNumber)
				.orElseThrow(() -> new RuntimeException("Card not found"));

		cardRepository.delete(card);
	}

	@Override
	public CardResponseDto updateCard(String cardNumber, CardRequestDto dto) {

	    Card card = cardRepository.findByCardNumber(cardNumber)
	            .orElseThrow(() -> new RuntimeException("Card not found"));

	    card.setCardType(dto.getCardType());
	    card.setTotalLimit(dto.getTotalLimit());
	    card.setCustomerId(dto.getCustomerId());

	    return cardMapper.toDto(cardRepository.save(card));
	}
}
