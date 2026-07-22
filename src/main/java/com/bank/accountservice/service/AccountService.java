package com.bank.accountservice.service;

import com.bank.accountservice.dto.AccountCreateRequest;
import com.bank.accountservice.dto.AccountResponse;
import com.bank.accountservice.dto.AmountRequest;

public interface AccountService {

    AccountResponse createAccount(AccountCreateRequest request);

    AccountResponse getAccountById(Long id);

    Double getBalance(Long id);

    AccountResponse deposit(Long id, AmountRequest request);

    AccountResponse withdraw(Long id, AmountRequest request);

    AccountResponse freezeAccount(Long id);

    AccountResponse activateAccount(Long id);

    void closeAccount(Long id);

}