package behavioural.template;

public class PaymentGateway1 extends Order {
    @Override
    public void auth() {
        System.out.println("PaymentGateway1 Auth");
    }

    @Override
    public void debit() {
        System.out.println("PaymentGateway1 debit");
    }

    @Override
    public void credit() {
        System.out.println("PaymentGateway1 credit");
    }

    @Override
    public void invoice() {
        System.out.println("PaymentGateway1 invoice");
    }
}
