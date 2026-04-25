package b_Money;

import static org.junit.Assert.*;

import org.junit.Test;

public class AccountTest {

    @Test
    public void testDeposit() {
        Currency c = new Currency("USD", 2.0);
        Account acc = new Account("acc1", c);

        acc.deposit(new Money(300, c));

        assertEquals(Integer.valueOf(300), acc.getBalance().getAmount());
    }

    @Test
    public void testWithdraw() {
        Currency c = new Currency("USD", 2.0);
        Account acc = new Account("acc1", c);

        acc.deposit(new Money(500, c));
        acc.withdraw(new Money(200, c));

        assertEquals(Integer.valueOf(300), acc.getBalance().getAmount());
    }

    @Test
    public void testTimedPaymentExists() {
        Currency c = new Currency("USD", 2.0);
        Bank bank = new Bank("ABC Bank", c);
        Account acc = new Account("acc1", c);

        acc.addTimedPayment(
                "pay1",
                2,
                1,
                new Money(100, c),
                bank,
                "acc2"
        );

        assertTrue(acc.timedPaymentExists("pay1"));
    }
}

