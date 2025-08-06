package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AccountResponse {
    private Integer accountNumber;
    private String productName;
    private Double amount;
    private String status;
    private String productType;
}
