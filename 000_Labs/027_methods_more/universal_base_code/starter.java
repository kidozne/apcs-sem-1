/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to the 67 ATM");
		System.out.println("1) Open new account(No Info)");
		System.out.println("2) Open new account(Name Only)");
		System.out.println("3) Open new account(Name + Initial Deposit)");
		int answer1 = sc.nextInt();
		BankAccount acc = new BankAccount();
		
		if(answer1==1){
			acc = new BankAccount();
			acc.print();
		}
		else if(answer1==2){
			sc.nextLine();
			System.out.println("Print the name for the bank account");
			String name1 = sc.nextLine();
			acc = new BankAccount(name1);
			acc.print();
		}
		else if(answer1==3){
			sc.nextLine();
			System.out.println("Print the name for the bank account");
			String name2 = sc.nextLine();
			System.out.println("Print the initial deposit for the bank account");
			int deposit = sc.nextInt();
			acc = new BankAccount(name2, deposit);
			acc.print();
		}
		else{
			System.out.println("That was not an answer. Rerun Program.");
		}
		sc.nextLine();
		System.out.println("Would to like to check your balance (Yes/yes/y/No/no/n)");
		String checkbalance = sc.nextLine();
		if(checkbalance.equals("Yes")){
			acc.printbalance();
		}
		else if(checkbalance.equals("yes")){
			acc.printbalance();
		}
		else if(checkbalance.equals("y")){
			acc.printbalance();
		}
		else if(checkbalance.equals("No")){
			System.out.println("Okay, thank you for creating an account");
		}
		else if(checkbalance.equals("no")){
			System.out.println("Okay, thank you for creating an account");
		}
		else if(checkbalance.equals("n")){
			System.out.println("Okay, thank you for creating an account");
		}
		else{
			System.out.println("That was not an answer. Rerun program.");
		}
		
		
		
		
		
	}
}
