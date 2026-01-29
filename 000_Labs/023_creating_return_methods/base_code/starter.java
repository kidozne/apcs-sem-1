/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your base number? ");
		int base = sc.nextInt();
		System.out.println("What is your exponent number?");
		int exponent = sc.nextInt();
		answer(base, exponent);
		



		
	}
	public static void answer(int a, int b){
		int hi = (int)(Math.pow(a, b));
		System.out.println("Your answer is: "+hi);
	}
	
}
