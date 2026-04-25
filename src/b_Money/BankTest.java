package b_Money;

import static org.junit.Assert.*;
import org.junit.Test;

public class BankTest {

    @Test
    public void testGetName() {
        Currency c = new Currency("USD", 2.0);
        Bank bank = new Bank("ABC Bank", c);

        assertEquals("ABC Bank", bank.getName());
    }

    @Test
    public void testGetCurrency() {
        Currency c = new Currency("USD", 2.0);
        Bank bank = new Bank("ABC Bank", c);

        assertEquals(c, bank.getCurrency());
    }

    @Test(expected = AccountDoesNotExistException.class)
    public void testGetBalance_AccountNotExist()
            throws Exception {

        Currency c = new Currency("USD", 2.0);
        Bank bank = new Bank("ABC Bank", c);

        bank.getBalance("acc1");
    }

    @Test(expected = AccountDoesNotExistException.class)
    public void testDeposit_AccountNotExist()
            throws Exception {

        Currency c = new Currency("USD", 2.0);
        Bank bank = new Bank("ABC Bank", c);

        bank.deposit("acc1", new Money(100, c));
    }

    @Test(expected = AccountExistsException.class)
    public void testOpenAccount_Duplicate()
            throws Exception {

        Currency c = new Currency("USD", 2.0);
        Bank bank = new Bank("ABC Bank", c);

        bank.openAccount("acc1");
        bank.openAccount("acc1");
    }
}

