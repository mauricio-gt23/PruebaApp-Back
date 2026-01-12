package com.finance.financeappback.controller;

import com.finance.financeappback.dto.AccountDTO;
import com.finance.financeappback.dto.ApiResponse;
import com.finance.financeappback.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AccountDTO>> getAccount(@PathVariable Long id) {
        AccountDTO account = accountService.getAccountById(id);
        ApiResponse<AccountDTO> response = ApiResponse.success(account, "Account retrieved successfully");
        return ResponseEntity.ok(response);
    }
}
