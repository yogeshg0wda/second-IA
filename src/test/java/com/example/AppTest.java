

package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testCircle() {
        App obj = new App();
        assertEquals(78.5, obj.circle(5), 0.001, "Area of circle with radius 5 should be 78.5");
    }

    @Test
    public void testSquare() {
        App obj = new App();
        assertEquals(16.0, obj.square(4), 0.001, "Area of square with side 4 should be 16.0");
    }
}
