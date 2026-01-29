/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	String owner;
	double accnumber;
	double balance;
	boolean active;
	

	// -------CONSTRUCTORS-------
	public BankAccount(){
			owner = ("Unknown");
			accnumber = 0;
			balance = 0;
			active = false;
	}
	public BankAccount(String owner){
			this.owner = owner;
			accnumber = 0;
			balance = 0;
			active = true;
		}
	public BankAccount(String owner, double accnumber){
			this.owner = owner;
			this.accnumber = accnumber;
			balance = 0;
			active = true;
		}
	public BankAccount(String owner, double accnumber, double balance){
			this.owner = owner;
			this.accnumber = accnumber;
			this.balance = balance;
			active = true;
		}
	

	// -------METHODS-------
	
	public void displayAccountInfo(){
		System.out.println("--- Account Info ---");
		System.out.println("Owner: "+ owner);
		System.out.println("Account Number: "+accnumber);
		System.out.println("Balance: "+balance);
		System.out.println("Status: "+active);
	}
	public double deposit(double money){
		balance = balance + money;
		return balance;
	}
	public void closeAccount(){
		active = false;
		System.out.println("Account closed for "+owner);
	}
	public void checkBalance(){
		System.out.println("Current Account Balance: $"+balance);
	}
	public double getBalance(){
		return balance;
	}
	public void withdraw(double withdrawal){
		
		if(balance<withdrawal){
			System.out.print("Insufficient funds");
		}
		else{
			balance = balance - withdrawal;
			System.out.println("Withdrew: $"+withdrawal);
		}
		
	}
	public String setOwner(String owner){
		this.owner = owner;
		return owner;
	}
	public String getOwner(){
		return owner;
	}
	
}