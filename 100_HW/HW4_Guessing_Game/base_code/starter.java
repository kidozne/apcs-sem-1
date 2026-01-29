/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("The goal of the game is to guess a word with two hints!");
	System.out.println();
	int question = (int)(Math.random()*3);
	
	if(question == 0){
		System.out.println("It's a planet in our solar system!");
		System.out.println("What is your guess?");
		String guess1 = sc.nextLine();
	if(guess1.equals("Earth")||(guess1.equals("earth"))){
		System.out.println("You got it first try! Woo!");
	}
	else{
		System.out.println("You sadly didn't guess right, here's another hint!");
		System.out.println("It's the only one with humans on it!");
		guess1 = sc.nextLine();
	if(guess1.equals("Earth")||(guess1.equals("earth"))){
		System.out.println("You got it! Woo!");
	}
	else{
		System.out.println("The answer was Earth, better luck next time!");
	}
	}
	}
	
	if(question == 1){
		System.out.println("It's a fruit!");
		System.out.println("What is your guess?");
		String guess2 = sc.nextLine();
	if(guess2.equals("Apple")||(guess2.equals("apple"))){
		System.out.println("You got it first try! Woo!");
	}
	else{
		System.out.println("You sadly didn't guess right, here's another hint!");
		System.out.println("It's a red fruit!");
		guess2 = sc.nextLine();
	if(guess2.equals("Apple")||(guess2.equals("apple"))){
		System.out.println("You got it! Woo!");
	}
	else{
		System.out.println("The answer was Apple, better luck next time!");
	}
	}
	}
	
	if(question == 2){
		System.out.println("It's a furry animal!");
		System.out.println("What is your guess?");
		String guess2 = sc.nextLine();
	if(guess2.equals("Cat")||(guess2.equals("cat"))){
		System.out.println("You got it first try! Woo!");
	}
	else{
		System.out.println("You sadly didn't guess right, here's another hint!");
		System.out.println("It's a feline friend!");
		guess2 = sc.nextLine();
	if(guess2.equals("Cat")||(guess2.equals("cat"))){
		System.out.println("You got it! Woo!");
	}
	else{
		System.out.println("The answer was Cat, better luck next time!");
	}
	}
	}
	
	
	
	}
}
