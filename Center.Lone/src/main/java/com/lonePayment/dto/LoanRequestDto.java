package com.lonePayment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LoanRequestDto {

    @NotNull
    private Long customerId;

    @NotBlank
    private String loanType;

    @Positive
    private Double totalAmount;

	
		
}
