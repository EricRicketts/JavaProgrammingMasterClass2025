package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    private BankAccount bankAccount, secondBankAccount;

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

    @Nested
    @DisplayName("test cannot change bank account type")
    class TestCannotChangeBankAccountType {

        @Test
        public void testCannotChangeBankAccountType() {
            BankAccountType expectedBankAccountType = BankAccountType.CHECKING;
            BankAccountType currentBankAccountType = bankAccount.getBankAccountType();
            assertEquals(expectedBankAccountType, currentBankAccountType);

            // Changing the reference variable currentBankAccountType will not change
            // the bankAccountType field in the object because the field is final in the class.
            currentBankAccountType = BankAccountType.SAVINGS;
            assertNotEquals(currentBankAccountType, bankAccount.getBankAccountType());
            assertEquals(expectedBankAccountType, bankAccount.getBankAccountType());
        }

        @Test
        public void testCannotChangeBankAccountBalance() {
            BigDecimal expectedBankAccountBalance = new BigDecimal("100.00");
            BigDecimal currentBankAccountBalance = bankAccount.getBalance();
            assertEquals(expectedBankAccountBalance, currentBankAccountBalance);

            // Changing the reference variable currentBankAccountBalance will not change
            // the balance field in the object because the field is final in the class.
            currentBankAccountBalance = new BigDecimal("200.00");
            assertNotEquals(currentBankAccountBalance, bankAccount.getBalance());
            assertEquals(expectedBankAccountBalance, bankAccount.getBalance());
        }
    }

    @Nested
    @DisplayName("test for equal bank accounts")
    class TestForEqualBankAccounts {

        @Test
        public void testEqualsBankAccounts() {
            secondBankAccount = new BankAccount(BankAccountType.CHECKING, new BigDecimal("100.00"));
            assertEquals(bankAccount, secondBankAccount);
        }

        @Test
        public void testNonEqualBankAccountsDifferentAccountType() {
            secondBankAccount = new BankAccount(BankAccountType.SAVINGS, new BigDecimal("100.00"));
            assertNotEquals(bankAccount, secondBankAccount);
        }

        @Test
        public void testNonEqualBankAccountsDifferentBalance() {
            secondBankAccount = new BankAccount(BankAccountType.CHECKING, new BigDecimal("101.00"));
            assertNotEquals(bankAccount, secondBankAccount);
        }
    }
}