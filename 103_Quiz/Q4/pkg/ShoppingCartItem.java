package pkg;
import java.util.*;

public class ShoppingCartItem{
    private String itemName;
    private double itemCost;
    private int quantity;
    
    public ShoppingCartItem(){
        itemName = "Nothing";
        itemCost = 0;
        quantity = 0;
    }
    public ShoppingCartItem(String itemName, double itemCost, int quantity){
        this.itemName = itemName;
        this.itemCost = itemCost;
        this.quantity = quantity;
    }
    public void cartToString(){
        System.out.println("You have "+quantity+" of "+itemName+" for $"+itemCost+" each.");
    }
    public String getItemName(){
        return itemName;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getTotalCost(){
        return itemCost*quantity;
    }
    public double getTotalWithTax(){
        return (itemCost*quantity*0.12)+(itemCost*quantity);
    }
    public double quantityToCostCalculator(int quantity){
        return quantity*itemCost;
    }
    public boolean compareItemCost(ShoppingCartItem hello){
        double item3cost = hello.getTotalCost();
        if(this.itemCost<item3cost){
            return true;
        }
        else{
            return false;
        }
    }
    public ShoppingCartItem copyCart(){
        ShoppingCartItem item1 = new ShoppingCartItem(itemName, itemCost, quantity);
        return item1;
        
    }
    
}
