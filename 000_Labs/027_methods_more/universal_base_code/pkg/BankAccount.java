/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
		String owner;
		int accnumber;
		static int nextaccnumber = (int)(Math.random()*951+50);
		int balance;
		boolean isactive;

	// -------CONSTRUCTORS-------
	public BankAccount(){
			owner = "Unknown";
			accnumber = 0;
			nextaccnumber = 0;
			balance = 0;
			isactive = false;
		}
		public BankAccount(String o){
			owner = o;
			accnumber = (int)(Math.random()*951+50);
			nextaccnumber = nextaccnumber + 1;
			balance = 0;
			isactive = true;
		}
		public BankAccount(String o, int b){
			owner = o;
			accnumber = (int)(Math.random()*951+50);
			nextaccnumber = nextaccnumber + 1;
			balance = b;
			isactive = true;
		}

	// -------METHODS-------
public void printbalance(){
	System.out.println("Balance : "+ balance);
}	

public void print(){
	System.out.println("Owner : "+ owner);
	System.out.println("Account number : "+ accnumber);
	System.out.println("Active : "+isactive);
	
}
}