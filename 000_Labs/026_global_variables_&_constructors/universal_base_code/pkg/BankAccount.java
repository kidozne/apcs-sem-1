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
		int balance;
		boolean isactive;

	// -------CONSTRUCTORS-------
		public BankAccount(){
			owner = "Unknown";
			accnumber = 0;
			balance = 0;
			isactive = false;
		}
		public BankAccount(String o, int a){
			owner = o;
			accnumber = a;
			balance = 0;
			isactive = true;
		}
		public BankAccount(String o, int a, int b, boolean i){
			owner = o;
			accnumber = a;
			balance = b;
			isactive = i;
		}

	// -------METHODS-------

public void print(){
	System.out.println("Owner : "+ owner);
	System.out.println("Account number : "+ accnumber);
	System.out.println("Balance : "+ balance);
	System.out.println("Active : "+isactive);
	
}
}