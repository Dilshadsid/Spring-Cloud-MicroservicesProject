package com.lonePayment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
@Table(name = "loans")
public class Loan extends BaseEntity {

    @Column(nullable = false)
    private Long customerId;

    @Column(unique = true, nullable = false)
    private String loanNumber;

    private String loanType;

    private Double totalAmount;

    private Double paidAmount;
}

