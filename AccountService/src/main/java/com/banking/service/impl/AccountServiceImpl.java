package com.banking.service.impl;

import com.banking.dto.AccountRequestDto;
import com.banking.dto.AccountResponseDto;
import com.banking.exception.AccountNotActiveException;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountStateException;
import com.banking.mapper.AccountMapper;
import com.banking.model.Account;
import com.banking.model.AccountStatus;
import com.banking.model.AccountType;
import com.banking.repository.AccountRepository;
import com.banking.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    @Override
    @Transactional
    public AccountResponseDto createNewAccount(AccountRequestDto request) {
        Account newAccount = new Account();
        String accountNumber = UUID.randomUUID().toString();
        newAccount.setAccountNumber(accountNumber);
        newAccount.setAccountName(request.getAccountName());
        newAccount.setAccountType(AccountType.valueOf(request.getAccountType().toUpperCase()));
        newAccount.setBalance(request.getInitialDeposit());
        newAccount.setAccountStatus(AccountStatus.ACTIVE);
        return accountMapper.toAccountResponseDto(accountRepository.save(newAccount));
    }

    @Override
    @Transactional
    public AccountResponseDto deposit(String accountNumber, BigDecimal amount) {
        Account account = findifAccountActive(accountNumber);
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        return accountMapper.toAccountResponseDto(account);
    }

    @Override
    @Transactional
    public AccountResponseDto withdraw(String accountNumber, BigDecimal amount) {
        Account account = findifAccountActive(accountNumber);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance for withdrawal. Current balance: " + account.getBalance());
        }
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
        return accountMapper.toAccountResponseDto(account);
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getAccountBalance(String accountNumber) {
        return findifAccountPresent(accountNumber).getBalance();
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponseDto getAccountDetails(String accountNumber) {
        Account account = findifAccountPresent(accountNumber);
        return accountMapper.toAccountResponseDto(account);
    }

    @Override
    @Transactional
    public AccountResponseDto freezeAccount(String accountNumber) {
        Account account = findifAccountActive(accountNumber);
        account.setAccountStatus(AccountStatus.FROZEN);
        accountRepository.save(account);
        return accountMapper.toAccountResponseDto(account);
    }

    @Override
    @Transactional
    public AccountResponseDto unfreezeAccount(String accountNumber) {
        Account account = findifAccountPresent(accountNumber);

        if (!account.getAccountStatus().equals(AccountStatus.FROZEN)) {
            throw new InvalidAccountStateException("Account with account number : " + accountNumber + " is not frozen.");
        }
        account.setAccountStatus(AccountStatus.ACTIVE);
        accountRepository.save(account);
        return accountMapper.toAccountResponseDto(account);
    }

    @Override
    @Transactional
    public AccountResponseDto closeAccount(String accountNumber) {
        Account account = findifAccountPresent(accountNumber);

        if(account.getAccountStatus().equals(AccountStatus.CLOSED)) {
            throw new InvalidAccountStateException("Account with account number : " + accountNumber + " is already closed.");
        }

        account.setAccountStatus(AccountStatus.CLOSED);
        accountRepository.save(account);
        return accountMapper.toAccountResponseDto(account);
    }

    private Account findifAccountPresent(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with account number: " + accountNumber));
    }

    private Account findifAccountActive(String accountNumber) {
        Account account = findifAccountPresent(accountNumber);
        if (!account.getAccountStatus().equals(AccountStatus.ACTIVE)) {
            throw new AccountNotActiveException("Account with account number : " + accountNumber + " is not active.");
        }
        return account;
    }
}
