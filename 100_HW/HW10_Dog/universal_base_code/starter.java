/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		Dog toto = new Dog("Toto", "Cairn Terrier");
		System.out.println("Dog name?");
		String dogname = sc.nextLine();
		System.out.println("What age should "+dogname+" be?");
		int dogage = sc.nextInt();
		Dog numberone = new Dog(dogname, dogage);
		System.out.println(dogname+" is a dog dog that is "+dogage+ " years old!");
		System.out.println("Toto is a Cairn Terrier that is 1 years old!");
		
		if(numberone.isSleeping()){
			System.out.println(dogname+ " is sleeping! Don't wake "+dogname+" up!");
		}
		else{
			System.out.println(dogname+" is awake!");
			System.out.println(dogname+" barks!");
		}
		if((toto.isSleeping())&&(numberone.isSleeping()==false)){
			System.out.println("Toto isn't sleeping!");
			System.out.println("Toto barks!");
		}
		else if((toto.isSleeping()==false)&&(numberone.isSleeping()==false)){
			System.out.println("Toto hears "+dogname);
			System.out.println("Toto barks!");
		}
		else{
			System.out.println("Toto is sleeping too!");
		}



	}
}
