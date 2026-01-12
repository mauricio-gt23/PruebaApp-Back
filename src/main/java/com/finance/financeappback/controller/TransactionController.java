package com.finance.financeappback.controller;

import com.finance.financeappback.util.ApiResponse;
import com.finance.financeappback.dto.response.TransactionDTO;
import com.finance.financeappback.dto.request.TransactionRequest;
import com.finance.financeappback.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TransactionDTO>> registerTransaction(
            @Valid @RequestBody TransactionRequest request) {

        TransactionDTO transaction = transactionService.registerTransaction(request);
        ApiResponse<TransactionDTO> response = ApiResponse.created(transaction, "Transacción registrada exitosamente");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
