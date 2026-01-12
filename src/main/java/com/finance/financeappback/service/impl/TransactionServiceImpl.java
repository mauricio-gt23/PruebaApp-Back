package com.finance.financeappback.service.impl;

import com.finance.financeappback.dao.AccountRepository;
import com.finance.financeappback.dao.TransactionRepository;
import com.finance.financeappback.dto.response.TransactionDTO;
import com.finance.financeappback.dto.request.TransactionRequest;
import com.finance.financeappback.exception.InsufficientBalanceException;
import com.finance.financeappback.exception.ResourceNotFoundException;
import com.finance.financeappback.mapper.EntityMapper;
import com.finance.financeappback.entity.Account;
import com.finance.financeappback.entity.Transaction;
import com.finance.financeappback.entity.TransactionType;
import com.finance.financeappback.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final EntityMapper mapper;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
            AccountRepository accountRepository,
            EntityMapper mapper) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public TransactionDTO registerTransaction(TransactionRequest request) {
        // 1. Validar que la cuenta existe
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cuenta no encontrada con id: " + request.getAccountId()));

        // 2. Validar tipo de transacción
        TransactionType type;
        try {
            type = TransactionType.valueOf(request.getType().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Tipo de transacción inválido. Debe ser DEPOSIT o WITHDRAWAL");
        }

        // 3. REGLA 1: Monto ya validado en DTO (@DecimalMin)
        BigDecimal amount = request.getAmount();

        // 4. REGLA 2: Validar saldo suficiente para retiros
        if (type == TransactionType.WITHDRAWAL) {
            if (account.getBalance().compareTo(amount) < 0) {
                throw new InsufficientBalanceException(
                        "Saldo insuficiente. Saldo actual: " + account.getBalance() +
                                ", Monto solicitado: " + amount);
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

        return mapper.toTransactionDTO(savedTransaction);
    }
}
