/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
			System.out.println("Enter something to encrypt: ");
			String message = sc.nextLine();
			System.out.println("How many digits shift: ");
			int num = sc.nextInt();
			System.out.println("Here is your encrypted code: ");
			System.out.println(Cipher.keyedEncode(message,num));
			
			
		
		

	}
}
