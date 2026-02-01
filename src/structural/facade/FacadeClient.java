package structural.facade;

public class FacadeClient {
    public static void main(String[] args) {
        InventoryService inventoryService = new InventoryService();
        InvoiceService invoiceService = new InvoiceService();
        PaymentService paymentService = new PaymentService();
        OrderService orderService = new OrderService(inventoryService, invoiceService, paymentService);
        orderService.placeOrder();
    }
}
