/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		michael.employeeToString();
		Employee dwightschrute = new Employee(1987, "Dwight","Schrute",4416.66);
		dwightschrute.employeeToString();
		Employee jimhalpert = new Employee(2474, "Jim","Halpert",4416.66);
		jimhalpert.employeeToString();
		Employee pambeesly = new Employee(2011, "Pam","Beesly",2250.0);
		pambeesly.employeeToString();
		Employee andrewgoonerboy = new Employee(6767, "Andrew","Goonerboy",0.1);
		andrewgoonerboy.employeeToString();
		dwightschrute.raiseSalary(6767);
		jimhalpert.raiseSalary(6767);
		pambeesly.raiseSalary(6767);
		andrewgoonerboy.raiseSalary(-6767);
		
		dwightschrute.employeeToString();
		System.out.println("Annual Salary : "+ dwightschrute.getAnnualSalary());
		
		jimhalpert.employeeToString();
		System.out.println("Annual Salary : "+ jimhalpert.getAnnualSalary());
		
		pambeesly.employeeToString();
		System.out.println("Annual Salary : "+ pambeesly.getAnnualSalary());
		
		andrewgoonerboy.employeeToString();
		System.out.println("Annual Salary : "+ andrewgoonerboy.getAnnualSalary());
		
		
		
		
		
	}
}
