package behavioural.interpreter;

public class InterpreterClient {
    public static void main(String[] args) {
        Context context = new Context();
        context.addToContext('a' , 1);
        context.addToContext('b', 2);
        context.addToContext('c', 3);
        context.addToContext('d', 4);

        ArithmeticExpression leftExpr1 = new TerminalExpression('a', context);
        ArithmeticExpression rightExpr1 = new TerminalExpression('b', context);
        ArithmeticExpression leftExpr = new NonTerminalExpression(leftExpr1, rightExpr1, '*');

        ArithmeticExpression leftExpr2 = new TerminalExpression('c', context);
        ArithmeticExpression rightExpr2 = new TerminalExpression('d', context);
        ArithmeticExpression rightExpr = new NonTerminalExpression(leftExpr2, rightExpr2, '*');

        ArithmeticExpression expr = new NonTerminalExpression(leftExpr, rightExpr, '+');
        System.out.println(expr.evaluate());
    }
}
