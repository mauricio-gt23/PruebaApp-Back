package com.finance.financeappback.service;

import com.finance.financeappback.dto.response.AccountDTO;

import java.math.BigDecimal;

public interface AccountService {

    AccountDTO getAccountById(Long id);

    AccountDTO createAccount(String accountNumber, BigDecimal initialBalance);
}
