package com.banking.dto;

import com.banking.model.AccountStatus;
import com.banking.model.AccountType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Schema(description = "Account Response Data Transfer Object")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponseDto {

    @Schema(name = "accountNumber", description = "Unique identifier for the account", example = "1234567890")
    private String accountNumber;

    @Schema(name = "accountName", description = "Name of the account holder", example = "John Doe")
    private String accountName;

    @Schema(name = "accountType", description = "Type of the account", example = "SAVINGS")
    private AccountType accountType;

    @Schema(name = "accountStatus", description = "Status of the account", example = "ACTIVE")
    private AccountStatus accountStatus;

    @Schema(name = "balance", description = "Current balance of the account", example = "1000.00")
    private BigDecimal balance;
}
