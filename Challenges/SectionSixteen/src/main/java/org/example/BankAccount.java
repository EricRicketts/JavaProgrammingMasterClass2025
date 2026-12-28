package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class BankAccount {

    private static String depositCeiling = "10000";
    private final BankAccountType accountType;
    private final BigDecimal balance;

    public BankAccount(BankAccountType accountType, BigDecimal initialBalance) {
        this.accountType = accountType;
        this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP);
    }

    public BankAccountType getBankAccountType() {
        return this.accountType;
    }

    public BigDecimal getBalance() {
        return this.balance;
    }

    @Override
    public String toString() {
        return "%s $%.2f".formatted(accountType, balance);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return accountType == that.accountType && Objects.equals(getBalance(), that.getBalance());
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountType, getBalance());
    }
}
