package com.banking.mapper;

import com.banking.dto.AccountResponseDto;
import com.banking.model.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountResponseDto toAccountResponseDto(Account account) {
        if (account == null) {
            return null;
        }
        return new AccountResponseDto(account.getAccountNumber(), account.getAccountName(), account.getAccountType(), account.getAccountStatus(), account.getBalance());
    }


}

