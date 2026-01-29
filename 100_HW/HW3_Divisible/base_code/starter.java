/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter an integer: ");
		int firstint = sc.nextInt();
		
		System.out.println("Please enter another integer: ");
		int secondint = sc.nextInt();
		
		boolean x = (firstint % 2 == 0);
		boolean y = (secondint % 2 == 0);
		boolean ax = (firstint%3==0);
		boolean ay = (secondint%3==0);
		boolean bx = (firstint%4==0);
		boolean by = (secondint%4==0);
		boolean cx = (firstint%5==0);
		boolean cy = (secondint%5==0);
		boolean axx=(firstint%3!=0);
		boolean bxx= (firstint%4!=0);
		boolean cxx =(firstint%5!=0);
		boolean ayy=(secondint%3!=0);
		boolean byy= (secondint%4!=0);
		boolean cyy =(secondint%5!=0);
		
		
		
		
		if(x){
			System.out.println(firstint + " is divisible by 2!");
		}
		else{
			System.out.println(firstint + " is not divisible by 2!");
		}
		
		if(ax){
			System.out.println(firstint + " is divisible by 3!");
		}
		
		if(bx){
			System.out.println(firstint + " is divisible by 4!");
		}
		if(cx){
			System.out.println(firstint + " is divisible by 5!");
		}
		if(axx && bxx && cxx){
			System.out.println(firstint + " is not divisible by 3, 4, or 5!");
		}

		
		System.out.println();
		
		if(y){
			System.out.println(secondint + " is divisible by 2!");
		}
		else{
			System.out.println(secondint + " is not divisible by 2!");
		}
		
		
		if(ay){
			System.out.println(secondint + " is divisible by 3!");
		}
	
		if(by){
			System.out.println(secondint + " is divisible by 4!");
		}
		
		
		if(cy){
			System.out.println(secondint + " is divisible by 5!");
		}
		if(ayy && byy && cyy){
			System.out.println(secondint + " is not divisible by 3, 4, or 5!");
		}	
	}
}
