/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 numbers to create a range for your random number");
		System.out.println("Please enter an integer: ");
		int numberone = sc.nextInt();
		
		System.out.println("Please enter another integer (bigger than the first): ");
		int numbertwo = sc.nextInt();
		
		while(numbertwo<numberone){
			System.out.println("Please enter another integer (bigger than the first): ");
			numbertwo = sc.nextInt();
		}
		
		System.out.println("Your range is "+numberone+" to "+numbertwo);
		System.out.println("Here are 5 numbers generated in that range.");
		
		int one =(int)(Math.random()*((numbertwo+1)-numberone)+numberone);
		int two =(int)(Math.random()*((numbertwo+1)-numberone)+numberone);
		int three =(int)(Math.random()*((numbertwo+1)-numberone)+numberone);
		int four =(int)(Math.random()*((numbertwo+1)-numberone)+numberone);
		int five =(int)(Math.random()*((numbertwo+1)-numberone)+numberone);
		System.out.println(one+", "+two+", "+three+", "+four+", "+five);
		
	}
}
