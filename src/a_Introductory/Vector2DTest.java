package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

public class Vector2DTest {

    @Test
    public void testDotProduct() {
        Vector2D v1 = new Vector2D(1, 2);
        Vector2D v2 = new Vector2D(3, 4);

        int result = v1.dotProduct(v2);

        assertEquals(11, result);
    }

    @Test
    public void testIsOrthogonalTo() {
        Vector2D v1 = new Vector2D(1, 1);
        Vector2D v2 = new Vector2D(1, -1);

        assertTrue(v1.isOrthogonalTo(v2));
    }
}

