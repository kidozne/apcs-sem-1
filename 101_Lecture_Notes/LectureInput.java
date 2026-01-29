/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double item1Price = 67.67;
        double item2Price = 6.76;
        double item3Price = 6.70;
        System.out.println("👑 Welcome to Clash Cafe! 👑");
        System.out.println("Here's our menu:");
        System.out.println("1. 🍔 Hog Burger - $" + item1Price);
        System.out.println("2. 🍟 The Logs - $" + item2Price);
        System.out.println("3. 🥤 Elixir - $" + item3Price);
        
        System.out.println("What's the name for the order?");
        String name = sc.nextLine();
        System.out.println();
        
        System.out.println("How many Hog Burgers would you like?");
        int quantity1 = sc.nextInt();
        System.out.println("How many Logs would you like?");
        int quantity2 = sc.nextInt();
        System.out.println("How many Elixir Bottles would you like?");
        int quantity3 = sc.nextInt();
        System.out.println();
        
        double total1 = quantity1*item1Price;
        double total2 = quantity2*item2Price;
        double total3 = quantity3*item3Price;
        double currenttotal= total1+total2+total3;
        System.out.println("Your current total is: $" + currenttotal);
        System.out.println("What percent would you like to tip?");
        
        double tippercent = sc.nextDouble();
        double tip = currenttotal*(tippercent/100);
        double grandtotal = tip + currenttotal;
        
        System.out.println(name +"'s Receipt:");
        System.out.println(quantity1 + "x Hog Burgers");
        System.out.println(quantity2 + "x Logs");
        System.out.println(quantity3 + "x Elixir Bottles");
        System.out.println("Tip"+ " ("+ tippercent +")");
        System.out.println("------------------------------------------");
        System.out.println("Grand Total = $" + grandtotal );
        System.out.println("------------------------------------------");
        System.out.println("Thanks for dining at Clash Cafe!");
        
        
        
        
	}
}
