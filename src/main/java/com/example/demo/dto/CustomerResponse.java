package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CustomerResponse {
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String status;
}
