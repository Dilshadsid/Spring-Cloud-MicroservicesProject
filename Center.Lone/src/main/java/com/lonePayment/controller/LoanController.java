package com.lonePayment.controller;

import java.util.Arrays;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lonePayment.dto.ContactResponse;
import com.lonePayment.dto.LoanRequestDto;
import com.lonePayment.dto.LoanResponseDto;
import com.lonePayment.entity.Loan;
import com.lonePayment.service.LoanService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

	private final LoanService loanService;

	@PostMapping("/create")
	public LoanResponseDto create(@Valid @RequestBody LoanRequestDto dto) {
		return loanService.createLoan(dto);
	}

	@GetMapping("/{loanNumber}")
	public LoanResponseDto get(@PathVariable("loanNumber") String loanNumber) {
		return loanService.getLoan(loanNumber);
	}

	 @PutMapping("/{loanNumber}")
	    public LoanResponseDto update(
	            @PathVariable String loanNumber,
	            @Valid @RequestBody LoanRequestDto dto) {
	        return loanService.updateLoan(loanNumber, dto);
	    }

	   
	    @DeleteMapping("/{loanNumber}")
	    public String delete(@PathVariable String loanNumber) {
	        loanService.deleteLoan(loanNumber);
	        return "Loan deleted successfully";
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
	                "Support1: +91-8888888888",
	                "Support2: +91-7777777777"
	        ));

	        return response;
	    }
}
