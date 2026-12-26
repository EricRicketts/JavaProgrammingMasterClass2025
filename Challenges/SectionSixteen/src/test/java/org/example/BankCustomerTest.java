package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankCustomerTest {

    private BankCustomer bankCustomer;
    private BankAccount firstAccount, secondAccount;

    @BeforeEach
    public void setUp() {
        firstAccount = new BankAccount(BankAccountType.CHECKING, new BigDecimal("100.00"));
        secondAccount = new BankAccount(BankAccountType.SAVINGS, new BigDecimal("200.00"));
        List<BankAccount> accounts = new ArrayList<>(List.of(
            new BankAccount(BankAccountType.CHECKING, new BigDecimal("100.00")),
            new BankAccount(BankAccountType.SAVINGS, new BigDecimal("200.00"))
        ));
        bankCustomer = new BankCustomer("Elmer Fudd", 231, accounts);
    }

    @Nested
    @DisplayName("test bank customer getters")
    class TestBankCustomerGetters {

        @Test
        public void testBankCustomerNameGetter() {
            assertEquals("Elmer Fudd", bankCustomer.getName());
        }

        @Test
        public void testBankCustomerIdGetter() {
            assertEquals(231, bankCustomer.getId());
        }

        @Test
        public void testBankCustomerAccountsGetter() {
            List<BankAccount> expectedBankAccounts = List.of(
                firstAccount, secondAccount
            );
            assertEquals(expectedBankAccounts, bankCustomer.getAccounts());
        }
    }
}
