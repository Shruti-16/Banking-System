package com.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "Request DTO for creating a new account")
@Data
public class AccountRequestDto {

    @Schema(name = "accountName", description = "Name of the account holder", example = "John Doe")
    @NotBlank(message = "Account name cannot be blank")
    @Size(min = 3, max = 50, message = "Account name must be between 3 and 50 characters")
    private String accountName;

    @Schema(name = "accountType", description = "Type of the account", example = "SAVINGS")
    @NotNull(message = "Account type cannot be null")
    private String accountType;

    @Schema(name = "initialDeposit", description = "Initial deposit amount", example = "1000.00")
    @NotNull(message = "Initial deposit cannot be null")
    private BigDecimal initialDeposit;

}
