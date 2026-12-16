package ru.nsu.vserova.task113;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.Test;

class BinaryOperationTest {

    @Test
    void testConstructorStoresOperandsAdd() {
        assertEquals(3, new Add(new Number(1), new Number(2)).eval(""));
    }

    @Test
    void testConstructorStoresOperandsSub() {
        assertEquals(2, new Sub(new Number(5), new Number(3)).eval(""));
    }

    @Test
    void testConstructorStoresOperandsMul() {
        assertEquals(12, new Mul(new Number(4), new Number(3)).eval(""));
    }

    @Test
    void testConstructorStoresOperandsDiv() {
        assertEquals(3, new Div(new Number(12), new Number(4)).eval(""));
    }

    @Test
    void testSimplifyConstants() {
        assertEquals("5",
                new Add(new Number(2), new Number(3))
                        .simplify().toString());

        assertEquals("2",
                new Sub(new Number(5), new Number(3))
                        .simplify().toString());
    }

    @Test
    void testSimplifyMultiplicationByZero() {
        assertEquals("0",
                new Mul(new Number(0), new Variable("x"))
                        .simplify().toString());
    }

    @Test
    void testSimplifyMultiplicationByOne() {
        assertEquals("x",
                new Mul(new Number(1), new Variable("x"))
                        .simplify().toString());
    }

    @Test
    void testSimplifyEqualSubexpressions() {
        assertEquals("0",
                new Sub(new Variable("x"), new Variable("x"))
                        .simplify().toString());
    }
}