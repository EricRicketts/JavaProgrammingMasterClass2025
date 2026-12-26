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
    @DisplayName("test make deposits and withdraws")
    class TestMakeDepositsAndWithdraws {

        @Test
        public void testMakeADeposit() {
            bankAccount.deposit(new BigDecimal("54.136"));
            assertEquals(new BigDecimal("154.14"), bankAccount.getBalance());
        }

        @Test
        public void testMakeAWithdraw() {
            bankAccount.withdraw(new BigDecimal("54.136"));
            assertEquals(new BigDecimal("45.86"), bankAccount.getBalance());
        }
    }

    @Nested
    @DisplayName("test exceptions for negative deposits or exceeding 10_000")
    class TestDepositExceptions {

        @Test
        public void testExceptionForNegativeDeposit() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> { bankAccount.deposit(new BigDecimal("-0.01")); }
            );

            assertEquals("Deposits or withdraws must be greater than or equal to zero", exception.getMessage());
        }

        @Test
        public void testExceptionForDepositGreaterThanTenThousand() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> { bankAccount.deposit(new BigDecimal("10000.01")); }
            );

            assertEquals("Deposits cannot be greater than 10000", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("test negative withdraws or too large a withdraw")
    class TestNegativeOrExcessiveWithdraw {

        @Test
        public void testExceptionForNegativeWithdraw() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> { bankAccount.withdraw(new BigDecimal("-0.01")); }
            );

            assertEquals("Deposits or withdraws must be greater than or equal to zero", exception.getMessage());
        }

        @Test
        public void testExceptionForExcessiveWithdraw() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> {
                    bankAccount.withdraw(new BigDecimal("100.01"));
                }
            );

            assertEquals("Withdraw amounts cannot exceed current balance", exception.getMessage());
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