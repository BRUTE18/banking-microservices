package com.bank.accountservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.bank.accountservice.dto.AccountCreateRequest;
import com.bank.accountservice.dto.AccountResponse;
import com.bank.accountservice.dto.AmountRequest;
import com.bank.accountservice.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(
            @Valid @RequestBody AccountCreateRequest request) {

        return new ResponseEntity<>(
                service.createAccount(request),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable Long id) {

        return ResponseEntity.ok(service.getAccountById(id));
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<Double> getBalance(@PathVariable Long id) {

        return ResponseEntity.ok(service.getBalance(id));
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountResponse> deposit(
            @PathVariable Long id,
            @Valid @RequestBody AmountRequest request) {

        return ResponseEntity.ok(service.deposit(id, request));
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountResponse> withdraw(
            @PathVariable Long id,
            @Valid @RequestBody AmountRequest request) {

        return ResponseEntity.ok(service.withdraw(id, request));
    }

    @PutMapping("/{id}/freeze")
    public ResponseEntity<AccountResponse> freeze(@PathVariable Long id) {

        return ResponseEntity.ok(service.freezeAccount(id));
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<AccountResponse> activate(@PathVariable Long id) {

        return ResponseEntity.ok(service.activateAccount(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> closeAccount(@PathVariable Long id) {

        service.closeAccount(id);

        return ResponseEntity.ok("Account closed successfully");
    }

}