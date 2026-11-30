package Day_7.Online_Shopping_order_Management;

public class Order {
    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;

    public Order() {}

    public Order(int orderId, Customer customer, Product product, int quantity) {
        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = product.getPrice() * quantity;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) {
        this.customer = customer;
        recalculateTotal();
    }
    public Product getProduct() { return product; }
    public void setProduct(Product product) {
        this.product = product;
        recalculateTotal();
    }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        recalculateTotal();
    }
    public double getTotalAmount() { return totalAmount; }

    private void recalculateTotal() {
        if (this.product != null) {
            this.totalAmount = this.product.getPrice() * this.quantity;
        }
    }
}