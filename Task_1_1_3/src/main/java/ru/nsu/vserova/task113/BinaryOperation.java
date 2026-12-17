package ru.nsu.vserova.task113;

/**
 * Промежуточный класс м/у Expression и Add, Div, Mul, Sub.
 *
 * <p>
 *     Нужен для того, чтобы не переписывать один и тот же код.
 *     Однако нельзя внести в Expression, тк эта часть не нужна потомкам Number и Variable.
 *
 * </p>
 */
public abstract class BinaryOperation extends Expression {
    protected final Expression left;
    protected final Expression right;

    /**
     * Бинарная операция с двумя операндами.
     *
     * @param left левый операнд.
     * @param right правый операнд.
     */
    protected BinaryOperation(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    /** Создает новую операцию того же типа. */
    protected abstract BinaryOperation recreate(Expression left, Expression right);
    /**
     * Возвращает символ операции, который используется при печати.
     *
     * @return символ операции в виде строки
     */
    protected abstract String symbol();

    /** Печатает (left symbol right) без перевода строки, через toString. */
    @Override
    public String toString() {
        return "(" + left + symbol() + right + ")";
    }

    /**
     * Упрощает бинарную операцию.
     */
    @Override
    public Expression simplify() {
        Expression l = left.simplify();
        Expression r = right.simplify();

        return simplifyOp(l, r); // вместо switch, чтобы каждый раз его не менять
    }

    protected Expression simplifyOp(Expression l, Expression r) {
        Expression res = recreate(l, r);

        // a. Если выражение можно вычислить без какого-либо означивания (т.е. в
        // нем нет переменных), то выражение заменяется на результат
        // вычисления.
        if (l instanceof Number && r instanceof Number) {
            return new Number(res.eval("")); // передаем пустую строку тк перменных нет
        }
        return res;
    }
}
