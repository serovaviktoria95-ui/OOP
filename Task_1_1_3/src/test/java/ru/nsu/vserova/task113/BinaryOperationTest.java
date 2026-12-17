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
    void testRecreate() {
        Expression x = new Variable("x");
        Expression a = new Number(2);
        Expression b = new Number(3);

        assertEquals("(2+3)",
                new Add(x, x).recreate(a, b).toString());

        assertEquals("(2-3)",
                new Sub(x, x).recreate(a, b).toString());

        assertEquals("(2*3)",
                new Mul(x, x).recreate(a, b).toString());

        assertEquals("(2/3)",
                new Div(x, x).recreate(a, b).toString());
    }
}