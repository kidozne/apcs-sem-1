/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Welcome to the Cookie Store!");
	System.out.println("What would you like your #1 cookie to be?");
	String first = sc.nextLine();
	ArrayList <String> arr = new ArrayList<String>();
	arr.add(first);
	int count = 2;
	String next = "";
	
	boolean choice = true;
	while(choice){
		System.out.println("Would you like another? (yes/no)");
		String answer = sc.nextLine();
		if(answer.equals("yes")){
			System.out.println("What would you like your #"+count+" cookie to be?");
			next = sc.nextLine();
			arr.add(next);
			count++;
		}
		if(answer.equals("no")){
			break;
		}
	}
	for(int x = 1; x<arr.size(); x++){
		System.out.println("Cookie #"+x+": "+arr.get(x-1));
	}


	}
}
