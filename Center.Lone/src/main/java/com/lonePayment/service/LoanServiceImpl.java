package com.lonePayment.service;

import org.springframework.stereotype.Service;

import com.lonePayment.dto.LoanRequestDto;
import com.lonePayment.dto.LoanResponseDto;
import com.lonePayment.entity.Loan;
import com.lonePayment.mapper.LoanMapper;
import com.lonePayment.repo.LoanRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

	private final LoanRepository repository;
	private final LoanMapper mapper;

	@Override
	public LoanResponseDto createLoan(LoanRequestDto dto) {
		Loan loan = mapper.toEntity(dto);
		return mapper.toDto(repository.save(loan));
	}

	@Override
	public LoanResponseDto getLoan(String loanNumber) {
		Loan loan = repository.findByLoanNumber(loanNumber).orElseThrow(() -> new RuntimeException("Loan not found"));
		return mapper.toDto(loan);
	}

	@Override
	public LoanResponseDto updateLoan(String loanNumber, LoanRequestDto dto) {

		Loan existingLoan = repository.findByLoanNumber(loanNumber)
				.orElseThrow(() -> new RuntimeException("Loan not found"));

		existingLoan.setCustomerId(dto.getCustomerId());
		existingLoan.setLoanType(dto.getLoanType());
		existingLoan.setTotalAmount(dto.getTotalAmount());

		Loan updatedLoan = repository.save(existingLoan);
		return mapper.toDto(updatedLoan);
	}

	@Override
	public void deleteLoan(String loanNumber) {

		Loan loan = repository.findByLoanNumber(loanNumber).orElseThrow(() -> new RuntimeException("Loan not found"));

		repository.delete(loan);
	}
}
