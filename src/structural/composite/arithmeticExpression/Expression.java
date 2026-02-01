package structural.composite.arithmeticExpression;

public class Expression implements ArithmeticExpression {
    private final ArithmeticExpression leftExpression;
    private final ArithmeticExpression rightExpression;
    private final char operator;

    public Expression(ArithmeticExpression leftExpression, ArithmeticExpression rightExpression, char operator) {
        this.leftExpression = leftExpression;
        this.rightExpression = rightExpression;
        this.operator = operator;
    }

    @Override
    public int evaluate() {
        if (operator == '+') {
            return leftExpression.evaluate() + rightExpression.evaluate();
        } else if (operator == '*') {
            return leftExpression.evaluate() * rightExpression.evaluate();
        } else {
            throw new IllegalArgumentException("Invalid operator");
        }
    }
}
