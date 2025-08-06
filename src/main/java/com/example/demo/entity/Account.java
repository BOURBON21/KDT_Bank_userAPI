package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "account")
@Getter @Setter

public class Account{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_number")
    private Integer accountNumber;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "customer_id")
    private Integer customerId;

    private Double amount;

    @Column(name = "opening_date")
    private LocalDate openingDate;

    @Column(name = "closing_date")
    private LocalDate closingDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_type")
    private ProductType productType;

    public enum Status {
        ACTIVE, SUSPENDED, CLOSED
    }

    public enum ProductType {
        LOAN, SAVINGS, DEPOSIT
    }
}