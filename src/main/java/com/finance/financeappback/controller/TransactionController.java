package com.finance.financeappback.controller;

import com.finance.financeappback.dto.TransactionDTO;
import com.finance.financeappback.dto.TransactionRequest;
import com.finance.financeappback.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionDTO> registerTransaction(
            @Valid @RequestBody TransactionRequest request) {

        TransactionDTO transaction = transactionService.registerTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }
}
