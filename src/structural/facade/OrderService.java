package structural.facade;

public class OrderService {
    private final InventoryService inventoryService;
    private final InvoiceService invoiceService;
    private final PaymentService paymentService;

    public OrderService(InventoryService inventoryService, InvoiceService invoiceService, PaymentService paymentService) {
        this.inventoryService = inventoryService;
        this.invoiceService = invoiceService;
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        inventoryService.getInventory();
        paymentService.pay();
        invoiceService.generateInvoice();
    }
}
