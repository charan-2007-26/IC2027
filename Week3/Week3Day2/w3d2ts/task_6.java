import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ShoppingCart{
    public  List<ShoppingCart> ShoppingCart=new ArrayList<>();
    String productName;
    double price;
    double quantity;
    
    
    public ShoppingCart() {
    }
    public ShoppingCart(List<ShoppingCart> shoppingCart) {
        ShoppingCart = shoppingCart;
    }
    public ShoppingCart(String productName, double price,double quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity=quantity;
    }
    public  void AddPRoduct(ShoppingCart cart){
    ShoppingCart.add(cart);
       
    }
    public void DisplayAll(){
        System.out.println(ShoppingCart);
    }
     public String toString(){
        return "Product Name : "+productName+" || price : "+price+" || Quantity : "+quantity;
     }

}
public class task_6 {
    public static void main(String[] args) {
        ShoppingCart shopCart=new ShoppingCart();
        Scanner sc=new Scanner(System.in);
        boolean con=true;
        while (con) {
            System.out.println("1.Add products to the cart.\r\n" + //
                        "2.Remove products from the cart.\r\n" + //
                        "3.Update product quantity.\r\n" + //
                        "4.Calculate the total cart amount.\r\n" + //
                        "5.Display the complete shopping cart.");
        System.out.println("Enter your choice :");
        int ch=sc.nextInt();
        switch (ch) {
            case 1: 
                 ShoppingCart cart=new ShoppingCart("electornics", 1500, 10);
                 cart.AddPRoduct(cart);
                 System.out.println("Successfully Added");
                break;

            case 2:
                shopCart.DisplayAll();
                break;
            case 6:
                con=false;
                break;
            default:
                break;
        }
        }
    }
}
