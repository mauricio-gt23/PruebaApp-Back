package com.finance.financeappback.service;

import com.finance.financeappback.dto.TransactionDTO;
import com.finance.financeappback.dto.TransactionRequest;

public interface TransactionService {

    TransactionDTO registerTransaction(TransactionRequest request);
}
