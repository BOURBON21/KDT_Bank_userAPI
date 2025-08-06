package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "transactions")
@Getter @Setter
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Integer transactionId;

    @Column(name = "account_number")
    private Integer accountNumber;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @Column(name = "transaction_type")
    private String transactionType;

    private Double amount;
    private String description;

    @Column(name = "balance_after_transaction")
    private Double balanceAfterTransaction;

    @Column(name = "counterparty_account")
    private String counterpartyAccount;

    @Column(name = "channel")
    private String channel;
}