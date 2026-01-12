package com.finance.financeappback.config;

import com.finance.financeappback.service.AccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AccountService accountService;

    public DataInitializer(AccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public void run(String... args) throws Exception {
        accountService.createAccount("MC-01", new BigDecimal("1000.00"));
        accountService.createAccount("JC-02", new BigDecimal("500.00"));

        System.out.println("✅ Sample accounts created successfully!");
        System.out.println("   - MC-01: $1000.00");
        System.out.println("   - JC-02: $500.00");
    }
}
