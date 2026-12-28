package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class BankCustomerTest {

    private BankCustomer bankCustomer, secondBankCustomer;
    private BankAccount firstAccount, secondAccount;
    private List<BankAccount> accounts;

    @BeforeEach
    public void setUp() {
        firstAccount = new BankAccount(BankAccountType.CHECKING, new BigDecimal("100.00"));
        secondAccount = new BankAccount(BankAccountType.SAVINGS, new BigDecimal("200.00"));
        accounts = new ArrayList<>(List.of(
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

    @Nested
    @DisplayName("test name and id checks")
    class TestNameAndIdChecks {

        @Test
        public void testNullNameCheck() {
            secondBankCustomer = new BankCustomer(null, 333, accounts);
            assertEquals("", secondBankCustomer.getName());
        }

        @Test
        public void testNullIdCheck() {
            secondBankCustomer = new BankCustomer("Foo Bar", null, accounts);
            assertEquals(0, secondBankCustomer.getId());
        }

        @Test
        public void testNegativeIdCheck() {
            secondBankCustomer = new BankCustomer("Foo Bar", -1, accounts);
            assertEquals(0, secondBankCustomer.getId());
        }
    }

    @Nested
    @DisplayName("test equality between bank customers")
    class TestEqualityBetweenBankCustomers {

        @Test
        public void testEqualBankCustomers() {
            secondBankCustomer = new BankCustomer("Elmer Fudd", 231, accounts);
            assertEquals(bankCustomer, secondBankCustomer);
        }

        @Test
        public void testNonEqualBankCustomersDifferentNames() {
            secondBankCustomer = new BankCustomer("Elmer Fuddy", 231, accounts);
            assertNotEquals(bankCustomer, secondBankCustomer);
        }

        @Test
        public void testNonEqualBankCustomersDifferentIds() {
            secondBankCustomer = new BankCustomer("Elmer Fudd", 232, accounts);
            assertNotEquals(bankCustomer, secondBankCustomer);
        }

        @Test
        public void testNonEqualBankCustomersDifferentAccounts() {
            secondAccount = new BankAccount(BankAccountType.SAVINGS, new BigDecimal("200.01"));
            List<BankAccount> newAccounts = new ArrayList<>(List.of(firstAccount, secondAccount));
            secondBankCustomer = new BankCustomer("Elmer Fudd", 231, newAccounts);

            assertNotEquals(bankCustomer, secondBankCustomer);
        }
    }

    @Nested
    @DisplayName("test final fields in bank customer cannot be changed")
    class TestBankCustomerFieldsAreImmutable {

        @Test
        public void testBankCustomerNameIsImmutable() {
            String name = bankCustomer.getName();
            assertEquals("Elmer Fudd", name);
            assertEquals("Elmer Fudd",  bankCustomer.getName());

            name = "Daffy Duck";
            assertEquals("Daffy Duck", name);
            assertEquals("Elmer Fudd",  bankCustomer.getName());
        }

        @Test
        public void testBankCustomerIdIsImmutable() {
            Integer id = bankCustomer.getId();
            assertEquals(231, id);
            assertEquals(231, bankCustomer.getId());

            id = 555;
            assertEquals(555, id);
            assertEquals(231, bankCustomer.getId());
        }

        @Test
        public void testBankCustomerBankAccountsAreImmutable() {
            List<BankAccount> bankAccounts = bankCustomer.getAccounts();
            assertEquals(accounts, bankAccounts);
            assertEquals(accounts, bankCustomer.getAccounts());

            bankAccounts = new ArrayList<>(List.of(
                new BankAccount(BankAccountType.MONEY_MARKET, new BigDecimal("100.00")),
                new BankAccount(BankAccountType.CHECKING, new BigDecimal("200.00"))
                )
            );
            assertNotEquals(bankAccounts, bankCustomer.getAccounts());
            assertEquals(accounts, bankCustomer.getAccounts());
        }
    }
}
