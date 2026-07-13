package com.example.bank.mapper;

import com.example.bank.dto.AccountDto;
import com.example.bank.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDto ad){
        Account a=new Account(
                ad.getId(),
                ad.getAccountName(),
                ad.getBalance()
        );
        return a;
    }

    public static AccountDto mapToDto(Account a){
        AccountDto ad=new AccountDto(
                a.getId(),
                a.getAccountName(),
                a.getBalance()
        );
        return ad;
    }

}
