package com.lonePayment.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lonePayment.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByLoanNumber(String loanNumber);
}

