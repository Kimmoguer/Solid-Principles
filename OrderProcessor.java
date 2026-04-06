public class OrderProcessor {
    private TotalCalculator totalCalculator;
    private OrderPlacer orderPlacer;
    private InvoiceGenerator invoiceGenerator;
    private NotificationService notificationService;

    public OrderProcessor(
            TotalCalculator totalCalculator,
            OrderPlacer orderPlacer,
            InvoiceGenerator invoiceGenerator,
            NotificationService notificationService) {
        this.totalCalculator = totalCalculator;
        this.orderPlacer = orderPlacer;
        this.invoiceGenerator = invoiceGenerator;
        this.notificationService = notificationService;
    }

    public void processOrder(OrderRequest request, String invoiceFileName) {
        double total = totalCalculator.calculateTotal(request.getPrice(), request.getQuantity());
        System.out.println("Order total: $" + total);

        orderPlacer.placeOrder(request.getCustomerName(), request.getAddress());
        invoiceGenerator.generateInvoice(invoiceFileName, total);
        notificationService.sendEmailNotification(
                request.getEmail(),
                "Your order has been placed successfully. Total: $" + total
        );
    }
}