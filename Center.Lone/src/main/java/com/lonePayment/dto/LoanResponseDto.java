package com.lonePayment.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LoanResponseDto {

    private String loanNumber;
    private String loanType;
    private Double totalAmount;
    private Double paidAmount;
}
