package com.cardsPayment.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cardsPayment.entity.Card;

public interface CardRepository extends JpaRepository<Card, Long> {
	Optional<Card> findByCardNumber(String cardNumber);
}