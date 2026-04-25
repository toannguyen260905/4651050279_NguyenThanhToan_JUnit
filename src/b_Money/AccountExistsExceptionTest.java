package b_Money;

import static org.junit.Assert.*;

import org.junit.Test;

public class AccountExistsExceptionTest {

    @Test
    public void testExceptionCreation() {
        AccountExistsException ex =
                new AccountExistsException();

        assertNotNull(ex);
    }

}

