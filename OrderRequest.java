public class OrderRequest {
    private String customerName;
    private String address;
    private String email;
    private double price;
    private int quantity;

    public OrderRequest(String customerName, String address, String email, double price, int quantity) {
        this.customerName = customerName;
        this.address = address;
        this.email = email;
        this.price = price;
        this.quantity = quantity;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}