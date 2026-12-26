package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class BankAccount {

    private static String depositCeiling = "10000";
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
        checkSignOfDepositOrWithdraw(depositAmount);
        checkForExcessiveDeposit(depositAmount);

        scaleDepositAmount(depositAmount);
    }

    public void withdraw(BigDecimal withdrawAmount) {
        checkSignOfDepositOrWithdraw(withdrawAmount);
        checkForExcessiveWithdraw(withdrawAmount);

        scaleWithdrawAmount(withdrawAmount);
    }

    private void checkSignOfDepositOrWithdraw(BigDecimal depositOrWithdrawAmount) {
        if (depositOrWithdrawAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Deposits or withdraws must be greater than or equal to zero");
        }
    }

    private void checkForExcessiveDeposit(BigDecimal depositAmount) {
        if (depositAmount.compareTo(new BigDecimal(depositCeiling)) > 0) {
            throw new IllegalArgumentException("Deposits cannot be greater than " + depositCeiling);
        }
    }

    private void checkForExcessiveWithdraw(BigDecimal withdrawAmount) {
        BigDecimal withdrawTest = this.balance.subtract(withdrawAmount);
        if (withdrawTest.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Withdraw amounts cannot exceed current balance");
        }
    }

    private void scaleDepositAmount(BigDecimal depositAmount) {
        BigDecimal scaledDeposit = depositAmount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.add(scaledDeposit);
    }

    private void scaleWithdrawAmount(BigDecimal withdrawAmount) {
        BigDecimal scaledWithdraw = withdrawAmount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.subtract(scaledWithdraw);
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
