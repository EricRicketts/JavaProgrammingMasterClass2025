package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class BankCustomer {

    private static int lastCustomerId = 10_000_000;
    private final String name;
    private final Integer id;
    private final List<BankAccount> accounts = new ArrayList<>();

    public BankCustomer(String name, BigDecimal checkingAmount, BigDecimal savingsAmount) {
        this.name = checkForNullName(name);
        this.id = lastCustomerId++;
        accounts.add(new BankAccount(BankAccountType.CHECKING, checkingAmount));
        accounts.add(new BankAccount(BankAccountType.SAVINGS, savingsAmount));
    }

    public String getName() {
        return name;
    }

    public Integer getId() {
        return id;
    }

    public List<BankAccount> getAccounts() {
        return new ArrayList<>(accounts);
    }

    @Override
    public String toString() {
        String[] accountStrings = new String[accounts.size()];
        Arrays.setAll(accountStrings, i -> accounts.get(i).toString());

        return "Customer: %s (id:%015d)%n\t%s%n".formatted(name, id, String.join("\n\t", accountStrings));
    }

    private String checkForNullName(String name) {
        return Objects.isNull(name) ? "" : name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankCustomer that = (BankCustomer) o;
        return Objects.equals(getName(), that.getName()) &&
            Objects.equals(getAccounts(), that.getAccounts());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getId(), getAccounts());
    }
}
