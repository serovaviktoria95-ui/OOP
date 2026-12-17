package ru.nsu.vserova.task113;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.Test;

class NumberTest {

    @Test
    void testToString() {
        assertEquals("42", new Number(42).toString());
    }

    @Test
    void testEval() {
        assertEquals(42, new Number(42).eval(""));
    }

    @Test
    void testDerivative() {
        assertEquals(0, new Number(42).derivative("x").eval(""));
    }

    @Test
    void testGetValue() {
        assertEquals(42, new Number(42).getValue());
    }

    @Test
    void testSimplify() {
        Number number = new Number(42);
        Expression simplified = number.simplify();

        assertEquals("42", simplified.toString());
        assertNotSame(number, simplified);
    }
}