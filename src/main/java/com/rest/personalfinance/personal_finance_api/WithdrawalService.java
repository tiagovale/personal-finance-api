package com.rest.personalfinance.personal_finance_api;

import com.rest.personalfinance.personal_finance_api.exception.InsufficientBalanceException;

import java.math.BigDecimal;

public class WithdrawalService {

    public BigDecimal withdraw(BigDecimal balance, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero"
            );
        }

        if (amount.compareTo(balance) > 0) {
            throw new InsufficientBalanceException();
        }

        return balance.subtract(amount);
    }
}
