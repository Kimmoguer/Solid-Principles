public class OrderTest {

    public static void main(String[] args) {
        OrderRequest request = new OrderRequest(
                "John Doe",
                "123 Main St",
                "johndoe@example.com",
                10.0,
                2
        );

        TotalCalculator calculator = new SimpleTotalCalculator();
        OrderPlacer placer = new OnlineOrderPlacer();
        InvoiceGenerator invoiceGenerator = new PDFInvoiceGenerator();
        NotificationService notificationService = new EmailNotificationService();

        OrderProcessor orderProcessor = new OrderProcessor(
                calculator,
                placer,
                invoiceGenerator,
                notificationService
        );

        orderProcessor.processOrder(request, "order_123.pdf");
    }
}