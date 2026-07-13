package com.example.bank.dto;


import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
@Data
public class AccountDto {

    private Long id;
    private String accountName;
    private double balance;
}
