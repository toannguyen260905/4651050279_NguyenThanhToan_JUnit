package b_Money;

import static org.junit.Assert.*;
import org.junit.Test;

public class MoneyTest {

    @Test
    public void testGetAmount() {
        Currency c = new Currency("USD", 2.0);
        Money m = new Money(100, c);

        assertEquals(Integer.valueOf(100), m.getAmount());
    }

    @Test
    public void testGetCurrency() {
        Currency c = new Currency("USD", 2.0);
        Money m = new Money(100, c);

        assertEquals(c, m.getCurrency());
    }

    @Test
    public void testAdd() {
        Currency c = new Currency("USD", 2.0);
        Money m1 = new Money(100, c);
        Money m2 = new Money(50, c);

        Money result = m1.add(m2);

        assertEquals(Integer.valueOf(150), result.getAmount());
    }

    @Test
    public void testSub() {
        Currency c = new Currency("USD", 2.0);
        Money m1 = new Money(100, c);
        Money m2 = new Money(30, c);

        Money result = m1.sub(m2);

        assertEquals(Integer.valueOf(70), result.getAmount());
    }

    @Test
    public void testIsZero() {
        Currency c = new Currency("USD", 2.0);
        Money m = new Money(0, c);

        assertTrue(m.isZero());
    }
}

