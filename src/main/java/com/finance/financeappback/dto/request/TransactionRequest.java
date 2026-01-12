package com.finance.financeappback.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {

    @NotNull(message = "El ID de la cuenta es requerido")
    private Long accountId;

    @NotBlank(message = "El tipo de transacción es requerido")
    private String type; // "DEPOSIT" o "WITHDRAWAL"

    @NotNull(message = "El monto es requerido")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
    private BigDecimal amount; // REGLA 1: Monto debe ser mayor a cero
}
