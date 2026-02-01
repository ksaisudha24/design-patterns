package behavioural.interpreter;

public class TerminalExpression implements ArithmeticExpression {

    private final Character expression;
    private final Context context;

    public TerminalExpression(Character expression, Context context) {
        this.expression = expression;
        this.context = context;
    }

    @Override
    public int evaluate() {
        Character terminalChar = expression;
        if (context.getContext().containsKey(terminalChar))
            return this.context.getContext().get(terminalChar);
        return 0;
    }
}
