/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int i = 19;
		int [] arr = new int[20];
		while(i>=0){
			arr[i] = ((int)(Math.random()*10) + 1);
			i--;
		}
		System.out.println("These are the 20 numbers:");
		int b = 19;
		int a = 19;
		while(b>=0){
			System.out.print(arr[a]+" ");
			b--;
			a--;
		}
		
		int rando = ((int)(Math.random()*10) + 1);
		int g = 0;
		int dupeamount = 0;
		System.out.println();
		System.out.println("The random number to look for is "+rando);
		for(int ia = 0; ia<arr.length; ia++){
		if(rando==arr[g]){
			System.out.println("Duplicate found at index " +arr[rando]);
			g++;
			dupeamount++;
		}
		else{
			g++;
		}
		}
		
		System.out.println("Total number of duplicates for "+rando+" is "+dupeamount);
		int streak=0;
		while(streak<19)
		if(arr[streak]==arr[streak+1]){
			System.out.println("Two in a row found at indexes "+streak+" and "+(streak - 1)+". The number is "+arr[streak]);
			streak++;
		}
		else{
			streak++;
		}
	}
}
