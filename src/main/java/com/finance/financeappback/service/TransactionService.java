package com.finance.financeappback.service;

import com.finance.financeappback.dto.response.TransactionDTO;
import com.finance.financeappback.dto.request.TransactionRequest;

public interface TransactionService {

    TransactionDTO registerTransaction(TransactionRequest request);
}
