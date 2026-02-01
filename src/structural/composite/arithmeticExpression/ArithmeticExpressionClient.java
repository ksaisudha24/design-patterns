package structural.composite.arithmeticExpression;

public class ArithmeticExpressionClient {
    public static void main(String[] args) {
        ArithmeticExpression val1 = new Value('2');
        ArithmeticExpression val2 = new Value('3');

        ArithmeticExpression expression = new Expression(val1, val2, '+');

        ArithmeticExpression val3 = new Value('4');
        ArithmeticExpression expression1 = new Expression(val3, expression, '*');

        System.out.println(expression1.evaluate());
    }
}
