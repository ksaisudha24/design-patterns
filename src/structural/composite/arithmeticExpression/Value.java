package structural.composite.arithmeticExpression;

public class Value implements ArithmeticExpression {
    private char val;
    public Value(char val) {
        this.val = val;
    }

    @Override
    public int evaluate() {
        return this.val - '0';
    }
}
