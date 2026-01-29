/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Pick a number between 1-1000: ");
	int number = sc.nextInt();
	
	int thousand = (int)(Math.random()*1000);
	
	
	if(number==thousand){
	System.out.println("Your number was the random number! aint no way howd you do that");
	}
	else{
	System.out.println("Your number wasn't the random number. The number was "+thousand+".");
	}
	}
}
