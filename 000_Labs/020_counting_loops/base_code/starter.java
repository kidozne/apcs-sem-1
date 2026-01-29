/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your name: ");
		String name = sc.nextLine();
		
		System.out.println("Please enter an integer: ");
		int numero = sc.nextInt();
		int x = 1;
		while(x<=numero){
			System.out.println(x + ". " + name);
			x = x+1;
		}

		
		}
}
