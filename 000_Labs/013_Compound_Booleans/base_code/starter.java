/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your first number: ");
		int firstnumber = sc.nextInt();
		
		System.out.println("Please enter your second number: ");
		int secondnumber = sc.nextInt();
		
		System.out.println("Please enter your third number: ");
		int thirdnumber = sc.nextInt();
		
		if((firstnumber>secondnumber)&&(firstnumber>thirdnumber)){
			System.out.println("Your first number is the largest of the three!");
			System.out.println("The number was "+firstnumber+ ".");
		}
		else if((secondnumber>firstnumber)&&(secondnumber>thirdnumber)){
			System.out.println("Your second number is the largest of the three!");
			System.out.println("The number was "+secondnumber+ ".");
		}
		else if((thirdnumber>firstnumber)&&(thirdnumber>secondnumber)){
			System.out.println("Your third number is the largest of the three!");
			System.out.println("The number was "+thirdnumber+ ".");
		}
		if((firstnumber<secondnumber)&&(firstnumber<thirdnumber)){
			System.out.println("Your first number is the smallest of the three!");
			System.out.println("The number was "+firstnumber+ ".");
		}
		else if((secondnumber<firstnumber)&&(secondnumber<thirdnumber)){
			System.out.println("Your second number is the smallest of the three!");
			System.out.println("The number was "+secondnumber+ ".");
		}
		else if((thirdnumber<firstnumber)&&(thirdnumber<secondnumber)){
			System.out.println("Your third number is the smallest of the three!");
			System.out.println("The number was "+thirdnumber+ ".");
		}
		
	}
}
