/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		BankAccount a = new BankAccount("enzo", 67, 67, true);
		BankAccount b = new BankAccount("wieff", 676767);
		BankAccount c = new BankAccount();
		BankAccount d = new BankAccount("raffi", 67);
		a.print();
		System.out.println();
		b.print();
		System.out.println();
		c.print();
		System.out.println();
		d.print();
		
	}
}
