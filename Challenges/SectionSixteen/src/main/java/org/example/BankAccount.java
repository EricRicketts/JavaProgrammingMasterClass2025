package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BankAccount {

    private final BankAccountType accountType;
    private BigDecimal balance;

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

    public void deposit(BigDecimal depositAmount) {
        if (depositAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Deposits must be greater than or equal to zero");
        }
        if (depositAmount.compareTo(new BigDecimal("10000")) > 0) {
            throw new IllegalArgumentException("Deposits cannot be greater than 10_000");
        }
        BigDecimal scaledDepositAmount = depositAmount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.add(scaledDepositAmount);
    }

    public void withdraw(BigDecimal withdrawAmount) {
        if (withdrawAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Withdraws must be greater than or equal to zero");
        }
        BigDecimal withdrawTest = this.balance.subtract(withdrawAmount);
        if (withdrawTest.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Withdraw amounts cannot exceed current balance");
        }
        BigDecimal scaledDepositAmount = withdrawAmount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.subtract(scaledDepositAmount);
    }
}
