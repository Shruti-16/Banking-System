package com.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Error response DTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponseDto {
    @Schema(name = "message", description = "Error message", example = "Account not found")
    private String message;
    @Schema(name = "statusCode", description = "HTTP status code", example = "404")
    private int statusCode;
}
