public class PDFInvoiceGenerator implements InvoiceGenerator {

    @Override
    public void generateInvoice(String fileName, double total) {
        System.out.println("Invoice generated: " + fileName + " | Total: $" + total);
    }
}