package b_Money;

import java.util.Hashtable;

public class Bank {

    private Hashtable<String, Account> accountlist =
            new Hashtable<String, Account>();

    private String name;
    private Currency currency;

    public Bank(String name, Currency currency) {
        this.name = name;
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void openAccount(String accountid)
            throws AccountExistsException {

        if (accountlist.containsKey(accountid)) {
            throw new AccountExistsException();
        }

        accountlist.put(
                accountid,
                new Account(accountid, currency)
        );
    }

    public void deposit(String accountid, Money money)
            throws AccountDoesNotExistException {

        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        }

        accountlist.get(accountid).deposit(money);
    }

    public Integer getBalance(String accountid)
            throws AccountDoesNotExistException {

        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        }

        return accountlist.get(accountid)
                .getBalance()
                .getAmount();
    }
}

