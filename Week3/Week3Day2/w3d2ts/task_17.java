import java.util.HashMap;
import java.util.Map;

class product{
  String name;
  double price;
  int Stock_Quantity;
  public product(String name, double price, int stock_Quantity) {
    this.name = name;
    this.price = price;
    Stock_Quantity = stock_Quantity;
  }
@Override
  public String toString() {
    return "Name: " + name + ", Price: " + price + ", Stock: " + Stock_Quantity;
  }
}
public class task_17 {
    public static void main(String[] args) {
        HashMap<String,product> Inventory=new HashMap<>();
        //adding products
        Inventory.put("p101", new product("Rice", 2000, 7));
        Inventory.put("p102", new product("beans", 250, 12));
        Inventory.put("p103", new product("sugar", 150, 5));
        Inventory.put("p104", new product("colors", 3000, 10));
        
        
        //displaying the products
        System.out.println("All Products List");
        for (Map.Entry<String, product> entry : Inventory.entrySet()) {
           
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            
            }

        //displaying products with stock below 10
        System.out.println("products with stock below 10");
        for (Map.Entry<String, product> entry : Inventory.entrySet()) {
            if (entry.getValue().Stock_Quantity < 10) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            
        }
        //Update product details
        Inventory.replace("p104", new product("colors", 2500, 15));
        System.out.println(Inventory.get("p104"));
        //inventroy value
        System.out.println(Inventory.size());
    } 
    }
}