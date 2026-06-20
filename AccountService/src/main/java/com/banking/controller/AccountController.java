package com.banking.controller;

import com.banking.dto.AccountRequestDto;
import com.banking.dto.AccountResponseDto;
import com.banking.dto.ErrorResponseDto;
import com.banking.dto.TransactionRequestDto;
import com.banking.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Tag(name = "Account Management", description = "APIs for managing bank accounts")
@RestController
@RequestMapping("/api/accounts")
@AllArgsConstructor
@Validated
public class AccountController {

    private final AccountService accountService;

    @Operation(summary = "Create a new bank account",
            description = "Creates a new bank account with the provided details.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Account created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @PostMapping
    public ResponseEntity<AccountResponseDto> createAccount(@Valid @RequestBody AccountRequestDto accountRequestDto) {
        AccountResponseDto response = accountService.createNewAccount(accountRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get account details",
            description = "Retrieves the details of a bank account by account number.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account details retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDto> getAccount(@PathVariable("accountNumber") String accountNumber) {
        AccountResponseDto response = accountService.getAccountDetails(accountNumber);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Get account balance",
            description = "Retrieves the current balance of a bank account by account number.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account balance retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<BigDecimal> getAccountBalance(@PathVariable("accountNumber") String accountNumber) {
        BigDecimal balance = accountService.getAccountBalance(accountNumber);
        return ResponseEntity.status(HttpStatus.OK).body(balance);
    }

    @Operation(summary = "Deposit into account",
            description = "Deposits a specified amount into the bank account identified by account number.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deposit successful"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
            @ApiResponse(responseCode = "409", description = "Account not active",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<AccountResponseDto> deposit(@PathVariable("accountNumber") String accountNumber, @Valid @RequestBody TransactionRequestDto request) {
        AccountResponseDto response = accountService.deposit(accountNumber, request.getAmount());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Withdraw from account",
            description = "Withdraws a specified amount from the bank account identified by account number.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Withdrawal successful"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
            @ApiResponse(responseCode = "409", description = "Account not active",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
            @ApiResponse(responseCode = "422", description = "Insufficient balance for withdrawal",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<AccountResponseDto> withdraw(@PathVariable("accountNumber") String accountNumber, @Valid @RequestBody TransactionRequestDto request) {
        AccountResponseDto response = accountService.withdraw(accountNumber, request.getAmount());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Freeze account",
            description = "Freezes the bank account identified by account number, preventing any transactions from being made.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account frozen successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
            @ApiResponse(responseCode = "409", description = "Account not active",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @PatchMapping("/{accountNumber}/freeze")
    public ResponseEntity<AccountResponseDto> freeze(@PathVariable("accountNumber") String accountNumber) {
        AccountResponseDto response = accountService.freezeAccount(accountNumber);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Unfreeze account",
            description = "Unfreezes the bank account identified by account number, allowing transactions to be made again.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account unfrozen successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
            @ApiResponse(responseCode = "409", description = "Account is not frozen",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @PatchMapping("/{accountNumber}/unfreeze")
    public ResponseEntity<AccountResponseDto> unfreeze(@PathVariable("accountNumber") String accountNumber) {
    AccountResponseDto response = accountService.unfreezeAccount(accountNumber);
    return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Close account",
            description = "Closes the bank account identified by account number, preventing any further transactions and marking it as closed.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account closed successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
            @ApiResponse(responseCode = "409", description = "Account is already closed",content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
    })
    @PatchMapping("/{accountNumber}/close")
    public ResponseEntity<AccountResponseDto> close(@PathVariable("accountNumber") String accountNumber) {
        AccountResponseDto response = accountService.closeAccount(accountNumber);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}


