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
        BigDecimal scaledDepositAmount = depositAmount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.add(scaledDepositAmount);
    }

    public void withdraw(BigDecimal depositAmount) {
        BigDecimal scaledDepositAmount = depositAmount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.subtract(scaledDepositAmount);
    }
}
