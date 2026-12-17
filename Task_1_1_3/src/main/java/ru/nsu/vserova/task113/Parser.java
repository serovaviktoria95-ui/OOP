package ru.nsu.vserova.task113;

/**
 * Разбирает выражение.
 */
public class Parser {
    private final String str;
    private int pos = 0;

    /**
     * Убирает пробелы.
     */
    public Parser(String input) {
        this.str = input.replace(" ", "");
    }

    /**
     * Разбирает всю строку целиком.
     */
    public Expression parse() {
        if (str.isEmpty()) {
            throw new RuntimeException("Пустая строка");
        }
        Expression e = parseExpr();
        if (pos != str.length()) {
            throw new RuntimeException("Лишние символы на позиции " + pos);
        }
        return e;
    }

    /**
     * Проверяет, является ли символ цифрой.
     */
    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    /**
     * Сложение и вычитание.
     */
    private boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    /** Разбирает выражение, содержащее сложение и вычитание. */
    private Expression parseExpr() {
        Expression left = parseTerm();

        while (pos < str.length() && (str.charAt(pos) == '+'
                || str.charAt(pos) == '-')) {
            char operation = str.charAt(pos++);
            Expression right = parseTerm();

            left = switch (operation) {
                case '+' -> new Add(left, right);
                case '-' -> new Sub(left, right);
                default -> throw new RuntimeException("Неизвестный оператор");
            };
        }
        return left;
    }

    /** Умножение и деление. */
    private Expression parseTerm() {
        Expression left = parseFactor();

        while (pos < str.length() && (str.charAt(pos) == '*'
                || str.charAt(pos) == '/')) {
            char operation = str.charAt(pos++);
            Expression right = parseFactor();

            left = switch (operation) {
                case '*' -> new Mul(left, right);
                case '/' -> new Div(left, right);
                default -> throw new RuntimeException("Неизвестный оператор");
            };
        }
        return left;
    }

    /** Числа, переменные и скобки. */
    private Expression parseFactor() {
        if (pos >= str.length()) {
            throw new RuntimeException("Ожидалось выражение");
        }

        if (str.charAt(pos) == '(') {
            pos++;
            Expression e = parseExpr();

            if (pos >= str.length() || str.charAt(pos) != ')') {
                throw new RuntimeException("Ожидалась закрывающая скобка");
            }
            pos++;
            return e;
        }

        // иначе — токен число или переменная
        int start = pos;
        while (pos < str.length() && (isDigit(str.charAt(pos))
                || isLetter(str.charAt(pos)))) {
            pos++;
        }
        String token = str.substring(start, pos);

        if (isDigit(token.charAt(0))) {
            return new Number(Integer.parseInt(token));
        }
        return new Variable(token);
    }
}