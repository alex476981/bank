package com.example.bank.controller;

import com.example.bank.dto.AccountDto;
import com.example.bank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bank")
public class AccountController {

    @Autowired
    AccountService As;

    // Add account Rest API

    @PostMapping
    public ResponseEntity<AccountDto> add(@RequestBody AccountDto ad){
        return new ResponseEntity<>(As.createAccount(ad), HttpStatus.CREATED);
    }

    //Get Account Rest API

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountId(@PathVariable Long id){
        AccountDto ad=As.getAccountById(id);
        return ResponseEntity.ok(ad);
    }

    //Deposit Rest API

    /*Json 格式: "deposit":"1000" 變成double*/
    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id,
                                              @RequestBody Map<String,Double> request){

       Double amount=request.get("amount");
       AccountDto ad= As.deposit(id,amount);
       return ResponseEntity.ok(ad);
    }

    //WithDraw Rest API
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,@RequestBody Map<String,Double> request){

        Double amount=request.get("amount");
        AccountDto ad=As.withdraw(id,amount);
        return ResponseEntity.ok(ad);
    }

    //GetAll accounts Api
    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto>l=As.getAllAccounts();
        return ResponseEntity.ok(l);
    }

    //deleteAccount API

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        As.deleteAccount(id);
        return ResponseEntity.ok("帳號刪除成功");
    }

}
