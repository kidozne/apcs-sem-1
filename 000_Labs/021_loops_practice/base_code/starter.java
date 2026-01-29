/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int random = (int)(Math.random()*1000+1);
		int number = 0;
		
		while (number!=random){
			System.out.println("Please enter a number between 1 and 1000: ");
			number = sc.nextInt();
			
			if (number<random){
				System.out.println("Your number is too low.");
			}
			else if(number>random){
				System.out.println("Your number is too high.");
			}
			else{
				System.out.println("You got it!");
			}
		}
		



		
	}
}
