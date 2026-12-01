package com.rest.personalfinance.personal_finance_api.account;

import com.rest.personalfinance.personal_finance_api.WithdrawalService;
import com.rest.personalfinance.personal_finance_api.exception.InsufficientBalanceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    private AccountService accountService;

    @BeforeEach
    void setUp() {
        accountService = new AccountService(
                accountRepository,
                new WithdrawalService()
        );
    }

    @Test
    void shouldRejectWithdrawalWhenAccountDoesNotExist() {

        Long accountId = 999L;
        BigDecimal amount = new BigDecimal("30.00");

        when(accountRepository.findById(accountId))
                .thenReturn(Optional.empty());

        assertThrows(
                AccountNotFoundException.class,
                () -> accountService.withdraw(accountId, amount)
        );

        verify(accountRepository, never()).save(any());
    }

    @Test
    void shouldRejectWithdrawalWhenBalanceIsInsufficient() {

        Long accountId = 1L;
        BigDecimal amount = new BigDecimal("150.00");

        Account account = new Account();
        account.setId(accountId);
        account.setBalance(new BigDecimal("100.00"));

        when(accountRepository.findById(accountId))
                .thenReturn(Optional.of(account));

        assertThrows(
                InsufficientBalanceException.class,
                () -> accountService.withdraw(accountId, amount)
        );

        assertEquals(new BigDecimal("100.00"), account.getBalance());

        verify(accountRepository, never()).save(any());
    }
}