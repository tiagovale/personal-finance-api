package com.rest.personalfinance.personal_finance_api;

import com.rest.personalfinance.personal_finance_api.exception.InsufficientBalanceException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WithdrawalServiceTest {

    @Test
    void shouldReturnRemainingBalanceAfterValidWithdrawal() {

        WithdrawalService service = new WithdrawalService();

        BigDecimal balance = new BigDecimal("100.00");
        BigDecimal amount = new BigDecimal("30.00");

        BigDecimal result = service.withdraw(balance, amount);

        assertEquals(new BigDecimal("70.00"), result);
    }

    @Test
    void shouldRejectWithdrawalWhenBalanceIsInsufficient() {
        WithdrawalService service = new WithdrawalService();

        BigDecimal balance = new BigDecimal("100.00");
        BigDecimal amount = new BigDecimal("150.00");

        assertThrows(
                InsufficientBalanceException.class,
                () -> service.withdraw(balance, amount)
        );
    }

    @Test
    void shouldRejectNegativeWithdrawalAmount() {
        WithdrawalService service = new WithdrawalService();

        BigDecimal balance = new BigDecimal("100.00");
        BigDecimal amount = new BigDecimal("-20.00");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.withdraw(balance, amount)
        );
    }
    @Test
    void shouldRejectZeroWithdrawalAmount() {
        WithdrawalService service = new WithdrawalService();

        BigDecimal balance = new BigDecimal("100.00");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.withdraw(balance, BigDecimal.ZERO)
        );
    }

}