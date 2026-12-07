package Week3_tasks;
class Product{
    int product_ID;
    String name;
    double price;
    double quantity;
    public Product(int product_ID, String name, double price, double quantity) {
        this.product_ID = product_ID;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    void CalProductPrice(){
        double total_price=quantity*price;
        System.out.println("Product ID : "+product_ID);
        System.out.println("product name : "+name);
        System.out.println("product price : "+price);
        System.out.println("Product quantity : "+quantity);
        if (total_price>2000) {
            total_price-=(total_price*5)/100;
            System.out.println("Total price : "+total_price);
            
        }else{
             System.out.println("Total price : "+total_price);
            
        }

    }
}

public class w3t5 {
    public static void main(String[] args) {
        Product product=new Product(1, "rice", 1500,2 );
        product.CalProductPrice();
    }
    
}
