package behavioural.template;

public abstract class Order {
    public abstract void auth();
    public abstract void debit();
    public abstract void credit();
    public abstract void invoice();

    public void placeOrder() {
        auth();
        debit();
        credit();
        invoice();
    }
}
