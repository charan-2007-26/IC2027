package Day_7.Product_Inventory_Management;

import java.util.List;
import java.util.Scanner;

public class InventoryApp {
    public static void main(String[] args) {
        ProductOperations dao = new ProductDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Product  2. View All  3. Search  4. Update  5. Delete  6. Low Stock  7. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID Name Category Price Stock: ");
                    dao.addProduct(new Product(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble(), sc.nextInt()));
                    break;
                case 2:
                    printProducts(dao.viewProducts());
                    break;
                case 3:
                    System.out.print("Product ID: ");
                    Product p = dao.searchProduct(sc.nextInt());
                    System.out.println(p != null ? formatProduct(p) : "Not found");
                    break;
                case 4:
                    System.out.print("ID Name Category Price Stock: ");
                    dao.updateProduct(new Product(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble(), sc.nextInt()));
                    break;
                case 5:
                    System.out.print("Product ID: ");
                    dao.deleteProduct(sc.nextInt());
                    break;
                case 6:
                    System.out.print("Threshold: ");
                    printProducts(dao.getLowStockProducts(sc.nextInt()));
                    break;
                case 7:
                    sc.close();
                    return;
            }
        }
    }

    private static void printProducts(List<Product> products) {
        for (Product p : products) {
            System.out.println(formatProduct(p));
        }
    }

    private static String formatProduct(Product p) {
        return p.getProductId() + " | " + p.getProductName() + " | " + p.getCategory() + " | " + p.getPrice() + " | " + p.getStockQuantity();
    }
}
