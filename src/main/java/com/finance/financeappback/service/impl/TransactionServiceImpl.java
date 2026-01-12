package com.finance.financeappback.service.impl;

import com.finance.financeappback.dao.AccountRepository;
import com.finance.financeappback.dao.TransactionRepository;
import com.finance.financeappback.dto.TransactionDTO;
import com.finance.financeappback.dto.TransactionRequest;
import com.finance.financeappback.exception.InsufficientBalanceException;
import com.finance.financeappback.exception.ResourceNotFoundException;
import com.finance.financeappback.model.Account;
import com.finance.financeappback.model.Transaction;
import com.finance.financeappback.model.TransactionType;
import com.finance.financeappback.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Override
    @Transactional
    public TransactionDTO registerTransaction(TransactionRequest request) {
        // 1. Validar que la cuenta existe
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Account not found with id: " + request.getAccountId()));

        // 2. Validar tipo de transacción
        TransactionType type;
        try {
            type = TransactionType.valueOf(request.getType().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid transaction type. Must be DEPOSIT or WITHDRAWAL");
        }

        // 3. REGLA 1: Monto ya validado en DTO (@DecimalMin)
        BigDecimal amount = request.getAmount();

        // 4. REGLA 2: Validar saldo suficiente para retiros
        if (type == TransactionType.WITHDRAWAL) {
            if (account.getBalance().compareTo(amount) < 0) {
                throw new InsufficientBalanceException(
                        "Insufficient balance. Current balance: " + account.getBalance() +
                                ", Requested amount: " + amount);
            }
        }

        // 5. REGLA 3: Actualizar saldo correctamente
        if (type == TransactionType.DEPOSIT) {
            // Sumar para depósitos
            account.setBalance(account.getBalance().add(amount));
        } else {
            // Restar para retiros
            account.setBalance(account.getBalance().subtract(amount));
        }

        // 6. Crear y guardar la transacción
        Transaction transaction = new Transaction();
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setAccount(account);
        transaction.setCreatedAt(LocalDateTime.now());

        // 7. Guardar transacción y cuenta actualizada
        Transaction savedTransaction = transactionRepository.save(transaction);
        accountRepository.save(account);

        return mapToDTO(savedTransaction);
    }

    private TransactionDTO mapToDTO(Transaction transaction) {
        TransactionDTO dto = new TransactionDTO();
        dto.setId(transaction.getId());
        dto.setType(transaction.getType().name());
        dto.setAmount(transaction.getAmount());
        dto.setCreatedAt(transaction.getCreatedAt());
        dto.setAccountId(transaction.getAccount().getId());
        return dto;
    }
}
