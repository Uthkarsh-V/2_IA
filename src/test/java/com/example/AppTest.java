package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    private final App app = new App();

    @Test
    void testCircle() {
        assertEquals(78.5, app.circle(5), 0.001);
    }

    @Test
    void testSquare() {
        assertEquals(16.0, app.square(4), 0.001);
    }
}
