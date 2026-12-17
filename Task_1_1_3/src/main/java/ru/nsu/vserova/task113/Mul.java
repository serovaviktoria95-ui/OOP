package ru.nsu.vserova.task113;

import java.util.Map;

/**
 * Произведение двух операндов.
 */
public class Mul extends BinaryOperation {
    /**
     * Создаёт операцию умножения двух операндов.
     *
     * @param left левый операнд
     * @param right правый операнд
     */
    public Mul(Expression left, Expression right) {
        super(left, right);
    }

    /**
     * Возвращает символ операции умножения.
     */
    @Override
    protected String symbol() {
        return "*";
    }

    /**
     * (u * v)' = u'v + v'u.
     */
    @Override
    public Expression derivative(String var) {
        return new Add(
                new Mul(left.derivative(var), right),
                new Mul(left, right.derivative(var))
        );
    }

    /**
     * Вычисляет значение произведения при заданном означивании переменных.
     */
    @Override
    protected int eval(Map<String, Integer> vars) {
        return left.eval(vars) * right.eval(vars);
    }

    /** Создает новую операцию умножения с заданными операндами. */
    @Override
    protected BinaryOperation recreate(Expression left, Expression right) {
        return new Mul(left, right);
    }

    /** Проверяет, является ли выражение числом с заданным значением. */
    private boolean isNumber(Expression e, int value) {
        return e instanceof Number
                && ((Number) e).getValue() == value;
    }

    /** Умножение на 0 и 1. */
    @Override
    protected  Expression simplifyOp(Expression l, Expression r) {
        // b. Если выражение представляет из себя умножение на 0, то оно
        // заменяется на константу 0.
        if (isNumber(l, 0) || isNumber(r, 0)) {
            return new Number(0);
        }

        // c. Если выражение представляет из себя умножение на 1, то оно
        // заменяется на второй множитель.
        if (isNumber(l, 1)) {
            return r;
        }
        if (isNumber(r, 1)) {
            return l;
        }

        return super.simplifyOp(l, r);
    }
}