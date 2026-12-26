package org.example;

import java.util.List;
import java.util.Objects;

public class BankCustomer {

    private final String name;
    private final Integer id;
    private final List<BankAccount> accounts;

    public BankCustomer(String name, Integer id, List<BankAccount> accounts) {
        this.name = checkForNullName(name);
        this.id = checkForNegativeId(id);
        this.accounts = accounts;
    }

    public String getName() {
        return name;
    }

    public Integer getId() {
        return id;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    private String checkForNullName(String name) {
        return Objects.isNull(name) ? "" : name;
    }

    private Integer checkForNegativeId(Integer id) {
        if(Objects.isNull(id)) return 0;
        if (id < 0) return 0;
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankCustomer that = (BankCustomer) o;
        return Objects.equals(getName(), that.getName()) &&
            Objects.equals(getId(), that.getId()) &&
            Objects.equals(getAccounts(), that.getAccounts());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getId(), getAccounts());
    }
}
