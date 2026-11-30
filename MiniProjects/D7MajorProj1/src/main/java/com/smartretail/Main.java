package com.smartretail;

import com.smartretail.model.CartItem;
import com.smartretail.model.Customer;
import com.smartretail.model.Product;
import com.smartretail.model.Sale;
import com.smartretail.model.ShoppingCart;
import com.smartretail.model.StockHistory;
import com.smartretail.model.StoreEmployee;
import com.smartretail.model.User;
import com.smartretail.payment.CardPayment;
import com.smartretail.payment.CashPayment;
import com.smartretail.payment.Payment;
import com.smartretail.payment.UpiPayment;
import com.smartretail.service.BillingService;
import com.smartretail.service.CartService;
import com.smartretail.service.CustomerService;
import com.smartretail.service.InventoryService;
import com.smartretail.service.ProductService;
import com.smartretail.service.ReportService;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final ProductService products = new ProductService();
    private final CustomerService customers = new CustomerService();
    private final CartService cartService = new CartService(products);
    private final BillingService billing = new BillingService();
    private final InventoryService inventory = new InventoryService();
    private final ReportService reports = new ReportService();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        User user = new StoreEmployee(1, "Store operator");
        user.displayRole();
        boolean running = true;
        while (running) {
            System.out.println("\n=== Smart Retail Store ===");
            System.out.println("1. Products  2. Customers  3. Checkout  4. Inventory  5. Sales & reports  0. Exit");
            int choice = readInt("Choice: ");
            try {
                switch (choice) {
                    case 1: productMenu(); break;
                    case 2: customerMenu(); break;
                    case 3: checkoutMenu(); break;
                    case 4: inventoryMenu(); break;
                    case 5: reportMenu(); break;
                    case 0: running = false; break;
                    default: System.out.println("Choose a listed option.");
                }
            } catch (SQLException | IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Operation failed: " + exception.getMessage());
            }
        }
        scanner.close();
        System.out.println("Goodbye.");
    }

    private void productMenu() throws SQLException {
        boolean back = false;
        while (!back) {
            System.out.println("\nProducts: 1 Add  2 List  3 Search by ID  4 Search by category");
            System.out.println("5 Update product details/price  6 Delete  7 Low stock (<10)  0 Back");
            switch (readInt("Choice: ")) {
                case 1:
                    Product added = readProduct(0, 0);
                    System.out.println("Created product #" + products.addProduct(added));
                    break;
                case 2: printProducts(products.getAllProducts()); break;
                case 3:
                    printProduct(products.getProductById(readInt("Product ID: ")));
                    break;
                case 4:
                    printProducts(products.getProductsByCategory(readLine("Category: ")));
                    break;
                case 5:
                    int id = readInt("Product ID: ");
                    Product existing = products.getProductById(id);
                    if (existing == null) System.out.println("Product not found.");
                    else {
                        Product replacement = readProduct(id, existing.getStockQuantity());
                        products.updateProduct(replacement);
                        System.out.println("Product updated.");
                    }
                    break;
                case 6:
                    products.deleteProduct(readInt("Product ID: "));
                    System.out.println("Product deleted.");
                    break;
                case 7: printProducts(products.getLowStockProducts(10)); break;
                case 0: back = true; break;
                default: System.out.println("Choose a listed option.");
            }
        }
    }

    private void customerMenu() throws SQLException {
        boolean back = false;
        while (!back) {
            System.out.println("\nCustomers: 1 Register  2 List  3 Search by ID  4 Search by phone");
            System.out.println("5 Search by city  6 Update  7 Delete  0 Back");
            switch (readInt("Choice: ")) {
                case 1:
                    System.out.println("Created customer #" + customers.addCustomer(readCustomer(0)));
                    break;
                case 2: printCustomers(customers.getAllCustomers()); break;
                case 3: printCustomer(customers.getCustomerById(readInt("Customer ID: "))); break;
                case 4: printCustomer(customers.getCustomerByPhone(readLine("Phone: "))); break;
                case 5: printCustomers(customers.getCustomersByCity(readLine("City: "))); break;
                case 6:
                    int updateId = readInt("Customer ID: ");
                    if (customers.getCustomerById(updateId) == null) System.out.println("Customer not found.");
                    else {
                        customers.updateCustomer(readCustomer(updateId));
                        System.out.println("Customer updated.");
                    }
                    break;
                case 7:
                    customers.deleteCustomer(readInt("Customer ID: "));
                    System.out.println("Customer deleted.");
                    break;
                case 0: back = true; break;
                default: System.out.println("Choose a listed option.");
            }
        }
    }

    private void checkoutMenu() throws SQLException {
        int customerId = readInt("Customer ID: ");
        Customer customer = customers.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found; register the customer first.");
            return;
        }
        ShoppingCart cart = cartService.getCart();
        boolean checkout = false;
        while (!checkout) {
            System.out.println("\nCart for " + customer.getCustomerName() + ": 1 Add product  2 Remove product");
            System.out.println("3 View cart  4 Pay and checkout  0 Cancel");
            switch (readInt("Choice: ")) {
                case 1:
                    cartService.addProduct(readInt("Product ID: "), readInt("Quantity: "));
                    System.out.println("Added to cart.");
                    break;
                case 2:
                    if (!cartService.removeProduct(readInt("Product ID to remove: "))) System.out.println("Item not in cart.");
                    break;
                case 3: printCart(cart); break;
                case 4:
                    if (cart.isEmpty()) {
                        System.out.println("The cart is empty.");
                        break;
                    }
                    Payment payment = readPayment();
                    int saleId = billing.checkout(customerId, cart, payment);
                    System.out.println("Checkout completed. Sale #" + saleId);
                    checkout = true;
                    break;
                case 0:
                    cart.clear();
                    checkout = true;
                    break;
                default: System.out.println("Choose a listed option.");
            }
        }
    }

    private void inventoryMenu() throws SQLException {
        boolean back = false;
        while (!back) {
            System.out.println("\nInventory: 1 View stock  2 Add stock  3 Product stock history  0 Back");
            switch (readInt("Choice: ")) {
                case 1:
                    for (Map.Entry<Integer, Integer> entry : inventory.getStockLevels().entrySet()) {
                        System.out.println("Product " + entry.getKey() + " | stock " + entry.getValue());
                    }
                    break;
                case 2:
                    inventory.addStock(readInt("Product ID: "), readInt("Quantity to add: "));
                    System.out.println("Stock added.");
                    break;
                case 3:
                    List<StockHistory> history = inventory.getStockHistory(readInt("Product ID: "));
                    for (StockHistory item : history) {
                        System.out.println(item.getChangeDate() + " | " + item.getChangeType() + " | " + item.getQuantity());
                    }
                    if (history.isEmpty()) System.out.println("No stock history found.");
                    break;
                case 0: back = true; break;
                default: System.out.println("Choose a listed option.");
            }
        }
    }

    private void reportMenu() throws SQLException {
        boolean back = false;
        while (!back) {
            System.out.println("\nReports: 1 Sales history  2 Revenue and average  3 Best sellers");
            System.out.println("4 Payment-mode revenue  0 Back");
            switch (readInt("Choice: ")) {
                case 1:
                    for (Sale sale : reports.getSales()) {
                        System.out.printf("#%d | customer %d | %s | %.2f | %s%n", sale.getSaleId(),
                                sale.getCustomerId(), sale.getSaleDate(), sale.getTotalAmount(), sale.getPaymentMode());
                    }
                    break;
                case 2:
                    System.out.printf("Total revenue: %.2f%nAverage sale: %.2f%n",
                            reports.getTotalRevenue(), reports.getAverageSale());
                    break;
                case 3:
                    for (Map.Entry<String, Integer> entry : reports.getBestSellers().entrySet()) {
                        System.out.println(entry.getKey() + " | units sold " + entry.getValue());
                    }
                    break;
                case 4:
                    for (Map.Entry<String, Double> entry : reports.getPaymentBreakdown().entrySet()) {
                        System.out.printf("%s | revenue %.2f%n", entry.getKey(), entry.getValue());
                    }
                    break;
                case 0: back = true; break;
                default: System.out.println("Choose a listed option.");
            }
        }
    }

    private Payment readPayment() {
        System.out.println("Payment: 1 Cash  2 UPI  3 Card");
        switch (readInt("Choice: ")) {
            case 1: return new CashPayment();
            case 2: return new UpiPayment(readLine("UPI ID: "));
            case 3: return new CardPayment(readLine("Card number (12-19 digits): "));
            default: throw new IllegalArgumentException("Invalid payment method.");
        }
    }

    private Product readProduct(int id, int stock) {
        String name = readLine("Name: ");
        String category = readLine("Category: ");
        double price = readDouble("Price: ");
        if (id == 0) stock = readInt("Initial stock: ");
        String supplier = readLine("Supplier: ");
        return new Product(id, name, category, price, stock, supplier);
    }

    private Customer readCustomer(int id) {
        return new Customer(id, readLine("Name: "), readLine("Phone: "),
                readLine("Email: "), readLine("City: "));
    }

    private void printProducts(List<Product> list) {
        if (list.isEmpty()) System.out.println("No products found.");
        for (Product product : list) System.out.println(product);
    }

    private void printProduct(Product product) {
        System.out.println(product == null ? "Product not found." : product);
    }

    private void printCustomers(List<Customer> list) {
        if (list.isEmpty()) System.out.println("No customers found.");
        for (Customer customer : list) System.out.println(customer);
    }

    private void printCustomer(Customer customer) {
        System.out.println(customer == null ? "Customer not found." : customer);
    }

    private void printCart(ShoppingCart cart) {
        for (CartItem item : cart.getItems()) {
            System.out.printf("%s x %d = %.2f%n", item.getProduct().getProductName(),
                    item.getQuantity(), item.getSubtotal());
        }
        System.out.printf("Total: %.2f%n", cart.getTotal());
    }

    private int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try { return Integer.parseInt(value); }
            catch (NumberFormatException exception) { System.out.println("Enter a whole number."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try { return Double.parseDouble(value); }
            catch (NumberFormatException exception) { System.out.println("Enter a valid number."); }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
