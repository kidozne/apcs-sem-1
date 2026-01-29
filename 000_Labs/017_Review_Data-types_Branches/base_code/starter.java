/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("What is your name?");
	String name = sc.nextLine();
	System.out.println("What is your title? Ex: Slayer of Dragons");
	String title = sc.nextLine();
	System.out.println("Would you like to be a Wizard, Warrior, or Rogue?");
	String what = sc.nextLine();
	
	if((what.equals("Warrior")) || (what.equals("warrior"))){
		System.out.println("You've chosen the Warrior! For honor!");
	}
	else if((what.equals("Wizard"))||(what.equals("wizard"))){
		System.out.println("You've chosen the Wizard! Excelsior!");
	}
	else if((what.equals("Rogue"))||(what.equals("rogue"))){
		System.out.println("You've chosen the Rogue! How cunning!");
	}
	else{
		System.out.println("You've decided not to chose a role. Rerun program.");
	}
	System.out.println();
	System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
	System.out.println("Strength (1-10):");
	int strength = sc.nextInt();
	int points = 20;
	while(strength>10){
		System.out.println("Please input a smaller value. Strength (1-10):");
		strength = sc.nextInt();
	}
	System.out.println("You have "+ (points - strength) +" left to spend.");
	
	System.out.println();
	System.out.println("Dexterity (1-10):");
	int dexterity = sc.nextInt();
	while(dexterity>10){
		System.out.println("Please input a smaller value. Dexterity (1-10):");
		dexterity = sc.nextInt();
	}
	System.out.println("You have "+ (points - strength - dexterity) +" left to spend.");
	
	System.out.println();
	System.out.println("Intelligence (1-10):");
	int intelligence = sc.nextInt();
	while(intelligence>10){
		System.out.println("Please input a smaller value. Intelligence (1-10):");
		intelligence = sc.nextInt();
	}
	while(strength+dexterity+intelligence>20){
		System.out.println("You don't have enough points. Lower your value");
		intelligence = sc.nextInt();
	}
	System.out.println("You have "+ (points - strength - dexterity - intelligence) +" left to spend.");
	
	System.out.println();
	System.out.println("Charisma (1-10):");
	int charisma = sc.nextInt();
	while(charisma>10){
		System.out.println("Please input a smaller value. Charisma (1-10):");
		charisma = sc.nextInt();
	}
	while(strength+dexterity+intelligence+charisma>20){
		System.out.println("You don't have enough points. Lower your value");
		charisma = sc.nextInt();
	}
	
	System.out.println("---------------------------------------------------------------");
	
	System.out.println("You are "+name+", the "+title+" of CVHS.");
	System.out.println("You're a "+what+" with the following stats!");
	System.out.println("Strength - "+ strength);
	System.out.println("Dexterity - "+ dexterity);
	System.out.println("Intelligence - "+ intelligence);
	System.out.println("Charisma - "+ charisma);
	System.out.println();
	System.out.println("Good luck on your next quest "+name+"!");
	
	}
}
