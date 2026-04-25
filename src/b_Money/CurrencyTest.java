package b_Money;

import static org.junit.Assert.*;
import org.junit.Test;

public class CurrencyTest {

    @Test
    public void testGetName() {
        Currency c = new Currency("USD", 2.0);

        assertEquals("USD", c.getName());
    }

    @Test
    public void testGetRate() {
        Currency c = new Currency("USD", 2.0);

        assertEquals(2.0, c.getRate(), 0.001);
    }

    @Test
    public void testSetRate() {
        Currency c = new Currency("USD", 2.0);

        c.setRate(3.5);

        assertEquals(3.5, c.getRate(), 0.001);
    }

    @Test
    public void testUniversalValue() {
        Currency c = new Currency("USD", 2.0);

        assertEquals(Integer.valueOf(200), c.universalValue(100));
    }

    @Test
    public void testValueInThisCurrency() {
        Currency usd = new Currency("USD", 2.0);
        Currency vnd = new Currency("VND", 1.0);

        assertEquals(Integer.valueOf(50),
                usd.valueInThisCurrency(100, vnd));
    }
}

