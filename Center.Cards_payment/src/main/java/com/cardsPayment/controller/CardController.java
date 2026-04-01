package com.cardsPayment.controller;

import java.util.Arrays;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cardsPayment.dto.CardRequestDto;
import com.cardsPayment.dto.CardResponseDto;
import com.cardsPayment.dto.ContactResponse;
import com.cardsPayment.service.CardService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping("/create")
    public CardResponseDto createCard(@Valid @RequestBody CardRequestDto dto) {
        return cardService.createCard(dto);
    }
    
   
    @GetMapping("/{cardNumber}")
    public CardResponseDto getCard(@PathVariable ("cardNumber") String cardNumber) {
        System.out.println("GET cardNumber = " + cardNumber);
        return cardService.getCardByNumber(cardNumber);
    }
    
    // UPDATE CARD
    @PutMapping("/update/{cardNumber}")
    public CardResponseDto updateCard(
            @PathVariable String cardNumber,
            @Valid @RequestBody CardRequestDto dto) {
        return cardService.updateCard(cardNumber, dto);
    }

    // DELETE CARD
    @DeleteMapping("/delete/{cardNumber}")
    public String deleteCard(@PathVariable String cardNumber) {
        cardService.deleteCard(cardNumber);
        return "Card deleted successfully";
    }
    
    @GetMapping("/api/contact-info")
    public ContactResponse getContactInfo() {

        ContactResponse response = new ContactResponse();
        response.setMessage("Contact details fetched successfully");

        // Contact details object
        ContactResponse.ContactDetails details = new ContactResponse.ContactDetails();
        details.setAdditionalProp1("Email: support@example.com");
        details.setAdditionalProp2("Phone: +91-9876543210");
        details.setAdditionalProp3("Address: Mumbai, India");

        response.setContactDetails(details);

        // On call support list
        response.setOnCallSupport(Arrays.asList(
                "Support1: +91-6666666666",
                "Support2: +91-5555555555"
        ));

        return response;
    }
}

