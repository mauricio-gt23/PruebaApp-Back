package com.finance.financeappback.service.impl;

import com.finance.financeappback.dao.AccountRepository;
import com.finance.financeappback.dto.response.AccountDTO;
import com.finance.financeappback.exception.ResourceNotFoundException;
import com.finance.financeappback.mapper.EntityMapper;
import com.finance.financeappback.entity.Account;
import com.finance.financeappback.service.AccountService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final EntityMapper mapper;

    public AccountServiceImpl(AccountRepository accountRepository, EntityMapper mapper) {
        this.accountRepository = accountRepository;
        this.mapper = mapper;
    }

    @Override
    public AccountDTO getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con id: " + id));

        return mapper.toAccountDTO(account);
    }

    @Override
    public AccountDTO createAccount(String accountNumber, BigDecimal initialBalance) {
        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(initialBalance);
        account.setCreatedAt(LocalDateTime.now());

        Account savedAccount = accountRepository.save(account);
        return mapper.toAccountDTO(savedAccount);
    }
}
