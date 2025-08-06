package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
public class TransactionResponse {
    private Integer transactionId;
    private LocalDate transactionDate;
    private String transactionType;
    private Double amount;
    private String description;
    private Double balanceAfterTransaction;
    private String channel;
}
