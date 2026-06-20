package com.banking.service;

import com.banking.dto.AccountRequestDto;
import com.banking.dto.AccountResponseDto;

import java.math.BigDecimal;

public interface AccountService {
    AccountResponseDto createNewAccount(AccountRequestDto account);
    AccountResponseDto deposit(String accountNumber, BigDecimal amount);
    AccountResponseDto withdraw(String accountNumber, BigDecimal amount);
    BigDecimal getAccountBalance(String accountNumber);
    AccountResponseDto getAccountDetails(String accountNumber);
    AccountResponseDto freezeAccount(String accountNumber);
    AccountResponseDto unfreezeAccount(String accountNumber);
    AccountResponseDto closeAccount(String accountNumber);
}
