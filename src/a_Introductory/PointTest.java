package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

public class PointTest {

    @Test
    public void testAdd() {
        Point p1 = new Point(2, 3);
        Point p2 = new Point(4, 5);

        Point result = p1.add(p2);

        assertEquals(Integer.valueOf(6), result.x);
        assertEquals(Integer.valueOf(8), result.y);
    }

    @Test
    public void testSub() {
        Point p1 = new Point(7, 9);
        Point p2 = new Point(2, 4);

        Point result = p1.sub(p2);

        assertEquals(Integer.valueOf(5), result.x);
        assertEquals(Integer.valueOf(5), result.y);
    }
}