package com.lonePayment.mapper;

import org.springframework.stereotype.Component;

import com.lonePayment.dto.LoanRequestDto;
import com.lonePayment.dto.LoanResponseDto;
import com.lonePayment.entity.Loan;

@Component
public class LoanMapper {

    public Loan toEntity(LoanRequestDto dto) {
        Loan loan = new Loan();
        loan.setCustomerId(dto.getCustomerId());
        loan.setLoanType(dto.getLoanType());
        loan.setTotalAmount(dto.getTotalAmount());
        loan.setPaidAmount(0.0);
        loan.setLoanNumber(generateLoanNumber());
        return loan;
    }

    public LoanResponseDto toDto(Loan loan) {
        LoanResponseDto dto = new LoanResponseDto();
        dto.setLoanNumber(loan.getLoanNumber());
        dto.setLoanType(loan.getLoanType());
        dto.setTotalAmount(loan.getTotalAmount());
        dto.setPaidAmount(loan.getPaidAmount());
        return dto;
    }

    private String generateLoanNumber() {
        return "LN" + System.currentTimeMillis();
    }
}
