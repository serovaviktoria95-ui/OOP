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

    /** Проверяет, является ли выражение числом с заданным значением. */
    private boolean isNumber(Expression e, int value) {
        return e instanceof Number
                && ((Number) e).getValue() == value;
    }

    /**
     * Упрощает бинарную операцию.
     */
    @Override
    public Expression simplify() {
        Expression l = left.simplify();
        Expression r = right.simplify();

        String op = symbol();

        // b. Если выражение представляет из себя умножение на 0, то оно
        // заменяется на константу 0.
        if (op.equals("*")) {
            if (isNumber(l, 0) || isNumber(r, 0)) {
                return new Number(0);
            }

            // с. Если выражение представляет из себя умножение на 1, то оно
            // заменяется на второй множитель.
            if (isNumber(l, 1)) {
                return r;
            }

            if (isNumber(r, 1)) {
                return l;
            }
        }

        // d. Если выражение представляет из себя вычитание двух одинаковых
        // подвыражений, то оно заменяется на константу 0.
        if (op.equals("-")
                && l.toString().equals(r.toString())) {
            return new Number(0);
        }

        // Создание новой операции, тк если было например ((2+3)*x) => (5*x)
        Expression result = switch (op) {
            case "+" -> new Add(l, r);
            case "-" -> new Sub(l, r);
            case "*" -> new Mul(l, r);
            case "/" -> new Div(l, r);
            default -> throw new RuntimeException(
                    "Неизвестная операция");
        };

        // a. Если выражение можно вычислить без какого-либо означивания (т.е. в
        // нем нет переменных), то выражение заменяется на результат
        // вычисления.
        if (l instanceof Number && r instanceof Number) {
            return new Number(result.eval("")); // передаем пустую строку тк перменных нет
        }

        return result;
    }
}
