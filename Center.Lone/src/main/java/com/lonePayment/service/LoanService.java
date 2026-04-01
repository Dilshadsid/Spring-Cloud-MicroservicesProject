package com.lonePayment.service;

import com.lonePayment.dto.LoanRequestDto;
import com.lonePayment.dto.LoanResponseDto;

public interface LoanService {
    LoanResponseDto createLoan(LoanRequestDto dto);
    
    LoanResponseDto getLoan(String loanNumber);
    
    LoanResponseDto updateLoan(String loanNumber, LoanRequestDto dto);
   
    void deleteLoan(String loanNumber);
}
