/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence.");
		String sentence = sc.nextLine();
		
		int x = sentence.indexOf(" ");
		if(x==-1){
			System.out.println(sentence);
		}
		
		String backwards = " ";
		
		
		for(int i = 0; i<sentence.length(); i++){
			int idk = sentence.lastIndexOf(" ");
			backwards = sentence.substring(idk + 1);
			sentence = sentence.substring(0, idk);
			System.out.print(backwards+ " ");
		if (sentence.indexOf(" ") == -1) {
				System.out.print(sentence);
                break;
		}
		}
		
		


		
	}
}