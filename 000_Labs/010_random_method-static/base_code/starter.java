/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		int zeronine = (int)(Math.random()*9);
		System.out.println("A number between 0 - 9: "+ zeronine);
		int oneten = (int)(Math.random()*10+ 1);
		System.out.println("A number between 1 - 10: " + oneten);
		double twothree = (Math.random() + 2.5);
		System.out.println("A number between 2.5 - 3.5: " + twothree);
		double wowow = (Math.random()*575 + 14);
		System.out.println("A double between 14 - 589: " + wowow);
		
	}
}
