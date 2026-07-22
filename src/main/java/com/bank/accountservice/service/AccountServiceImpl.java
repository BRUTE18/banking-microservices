package com.bank.accountservice.service;

import java.math.BigDecimal;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.accountservice.dto.AccountCreateRequest;
import com.bank.accountservice.dto.AccountResponse;
import com.bank.accountservice.dto.AmountRequest;
import com.bank.accountservice.entity.Account;
import com.bank.accountservice.entity.AccountStatus;
import com.bank.accountservice.exception.AccountNotFoundException;
import com.bank.accountservice.exception.BusinessException;
import com.bank.accountservice.repository.AccountRepository;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public AccountResponse createAccount(AccountCreateRequest request) {

        Account account = new Account();

        account.setCustomerId(request.getCustomerId());
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getBalance());
        account.setCurrency("INR");
        account.setStatus(AccountStatus.ACTIVE);
        account.setAccountNumber(generateAccountNumber());

        Account saved = repository.save(account);

        return mapToResponse(saved);
    }

    @Override
    public AccountResponse getAccountById(Long id) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        return mapToResponse(account);
    }

    @Override
    public Double getBalance(Long id) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        return account.getBalance().doubleValue();
    }

    @Override
    public AccountResponse deposit(Long id, AmountRequest request) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new BusinessException("Account is not active");
        }

        account.setBalance(account.getBalance().add(request.getAmount()));

        return mapToResponse(repository.save(account));
    }

    @Override
    public AccountResponse withdraw(Long id, AmountRequest request) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new BusinessException("Account is not active");
        }

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new BusinessException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(request.getAmount()));

        return mapToResponse(repository.save(account));
    }

    @Override
    public AccountResponse freezeAccount(Long id) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setStatus(AccountStatus.FROZEN);

        return mapToResponse(repository.save(account));
    }

    @Override
    public AccountResponse activateAccount(Long id) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setStatus(AccountStatus.ACTIVE);

        return mapToResponse(repository.save(account));
    }

    @Override
    public void closeAccount(Long id) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        account.setStatus(AccountStatus.CLOSED);

        repository.save(account);
    }

    private String generateAccountNumber() {

        Random random = new Random();

        String accountNumber;

        do {
            accountNumber = "ACC" + (100000000 + random.nextInt(900000000));
        } while (repository.existsByAccountNumber(accountNumber));

        return accountNumber;
    }

    private AccountResponse mapToResponse(Account account) {

        AccountResponse response = new AccountResponse();

        response.setId(account.getId());
        response.setCustomerId(account.getCustomerId());
        response.setAccountNumber(account.getAccountNumber());
        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());
        response.setCurrency(account.getCurrency());
        response.setStatus(account.getStatus());
        response.setCreatedAt(account.getCreatedAt());

        return response;
    }
}