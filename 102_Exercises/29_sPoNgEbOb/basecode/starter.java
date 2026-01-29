/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a word or phrase:");
		String original = sc.nextLine();
		
		
		while(original.indexOf(" ")!=-1){
			String sponge = original.substring(0, original.indexOf(" "));
			System.out.print(spongeword(sponge));
			original = original.substring(original.indexOf(" ")+1);
		}
		System.out.println(spongeword(original));
	}
		public static String spongeword(String original){
			String sponge = "";
		for(int x = 0; x<original.length(); x++){
			String letter = original.substring(x,x+1);
			
			if(x%2==0){
				letter = letter.toLowerCase();
			}
			else{
				letter = letter.toUpperCase();
			}
			sponge = sponge + letter;
		}
	}
}

