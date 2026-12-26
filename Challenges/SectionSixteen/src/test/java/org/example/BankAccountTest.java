package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankAccountTest {

    private BankAccount bankAccount;

    @BeforeEach
    public void setUp() {
        bankAccount = new BankAccount(BankAccountType.CHECKING, new BigDecimal("100.00"));
    }

    @Nested
    @DisplayName("test bank account getters")
    class TestBankAccountGetters {

        @Test
        public void testBankAccountTypeGetter() {
            assertEquals(BankAccountType.CHECKING, bankAccount.getBankAccountType());
        }

        @Test
        public void testBankAccountBalanceGetter() {
            assertEquals(new BigDecimal("100.00"), bankAccount.getBalance());
        }
    }

}