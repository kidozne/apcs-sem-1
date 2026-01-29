/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
System.out.println("Please enter a number:");
int number = sc.nextInt();

System.out.println("Here are the next 5 numbers of "+ number +":");
int multiple1 = number + 1;
int multiple2 = number + 2;
int multiple3 = number + 3;
int multiple4 = number + 4;
int multiple5 = number + 5;
System.out.println(number + ", " + multiple1 + ", " + multiple2 + ", " + multiple3 + ", " + multiple4 + ", " + multiple5);

System.out.println("Here are the next 5 multiples of "+ number+"!");
int number2 = number*2;
int number3 = number*3;
int number4 = number*4;
int number5 = number*5;
int number6 = number*6;
System.out.println(number + ", " + number2 + ", " + number3 + ", " + number4 + ", " + number5 + ", " + number6);

System.out.println("Here is "+ number+ " divided by 100!");
double divide100 = number/100.0;
System.out.println(divide100);

System.out.println("Here is "+ number+ " divided by 10!");
double divide10 = number/10.0;
System.out.println(divide10);

	}
}
