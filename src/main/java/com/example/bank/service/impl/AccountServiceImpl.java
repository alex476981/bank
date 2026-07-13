package com.example.bank.service.impl;

import com.example.bank.dto.AccountDto;
import com.example.bank.entity.Account;
import com.example.bank.mapper.AccountMapper;
import com.example.bank.repository.AccountRepository;
import com.example.bank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccountRepository ar;


    @Override
    public AccountDto createAccount(AccountDto ad) {
        Account a= AccountMapper.mapToAccount(ad);
        Account savedAcc= ar.save(a);

        return AccountMapper.mapToDto(savedAcc);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account a=ar.findById(id)
                .orElseThrow(()->new RuntimeException("帳號不存在"));

        return AccountMapper.mapToDto(a);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {
        Account a=ar.findById(id)
                .orElseThrow(()->new RuntimeException("帳號不存在"));


        double total=a.getBalance()+amount;
        a.setBalance(total);
        Account savedAcc= ar.save(a);

        return AccountMapper.mapToDto(savedAcc);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account a=ar.findById(id)
                .orElseThrow(()->new RuntimeException("帳號不存在"));

       if(a.getBalance() < amount){
           throw new RuntimeException("餘額不足");
       }

       double total=a.getBalance()-amount;
       a.setBalance(total);
       Account savedAcc=ar.save(a);

       return AccountMapper.mapToDto(savedAcc);
    }



    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> a=ar.findAll();
        return a.stream().map((account)->AccountMapper.mapToDto(account))
                .collect(Collectors.toList());


    }

    @Override
    public void deleteAccount(Long id) {

        Account a=ar.findById(id)
                .orElseThrow(()->new RuntimeException("帳號不存在"));

        ar.deleteById(id);

    }
}
