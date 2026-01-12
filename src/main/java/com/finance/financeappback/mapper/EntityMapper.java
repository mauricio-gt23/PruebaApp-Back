package com.finance.financeappback.mapper;

import com.finance.financeappback.dto.response.AccountDTO;
import com.finance.financeappback.dto.response.TransactionDTO;
import com.finance.financeappback.entity.Account;
import com.finance.financeappback.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

    public AccountDTO toAccountDTO(Account account) {
        if (account == null) {
            return null;
        }

        AccountDTO dto = new AccountDTO();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        dto.setCreatedAt(account.getCreatedAt());
        return dto;
    }

    public TransactionDTO toTransactionDTO(Transaction transaction) {
        if (transaction == null) {
            return null;
        }

        TransactionDTO dto = new TransactionDTO();
        dto.setId(transaction.getId());
        dto.setType(transaction.getType().name());
        dto.setAmount(transaction.getAmount());
        dto.setCreatedAt(transaction.getCreatedAt());
        dto.setAccountId(transaction.getAccount().getId());
        return dto;
    }
}
