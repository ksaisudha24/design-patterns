package behavioural.interpreter;

public class NonTerminalExpression implements ArithmeticExpression {
    private final ArithmeticExpression leftExpr;
    private final ArithmeticExpression rightExpr;
    private final Character operator;

    public NonTerminalExpression(ArithmeticExpression leftExpr, ArithmeticExpression rightExpr, Character operator) {
        this.leftExpr = leftExpr;
        this.rightExpr = rightExpr;
        this.operator = operator;
    }

    @Override
    public int evaluate() {
        return switch (operator) {
            case '+' -> leftExpr.evaluate() + rightExpr.evaluate();
            case '*' -> leftExpr.evaluate() * rightExpr.evaluate();
            default -> -1;
        };
    }
}
