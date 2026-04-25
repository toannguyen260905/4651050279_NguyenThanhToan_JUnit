package b_Money;

import static org.junit.Assert.*;

import org.junit.Test;

public class AccountDoesNotExistExceptionTest {

    @Test
    public void testExceptionCreation() {
        AccountDoesNotExistException ex =
                new AccountDoesNotExistException();

        assertNotNull(ex);
    }

}

