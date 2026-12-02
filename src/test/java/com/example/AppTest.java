package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private final App app = new App();

    @Test
    void testAdd() {
        assertEquals(15, app.add(10, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(5, app.subtract(10, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(50, app.multiply(10, 5));
    }

    @Test
    void testDivide() {
        assertEquals(2.0, app.divide(10, 5));
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> app.divide(10, 0));
    }
}