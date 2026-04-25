package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

public class QuadrilateralTest {

    @Test
    public void testIsRectangle() {
        Quadrilateral q = new Quadrilateral(
                new Point(0, 0),
                new Point(4, 0),
                new Point(4, 3),
                new Point(0, 3)
        );

        assertTrue(q.isRectangle());
    }

    @Test
    public void testIsSquare() {
        Quadrilateral q = new Quadrilateral(
                new Point(0, 0),
                new Point(2, 0),
                new Point(2, 2),
                new Point(0, 2)
        );

        assertTrue(q.isSquare());
    }
}

