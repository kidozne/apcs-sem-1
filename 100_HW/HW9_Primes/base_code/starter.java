/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input a number and we'll print out every prime until that number: ");
		int number = sc.nextInt();
		
		prime(number);
	}
	public static void prime(int number){
			int count = 2;
			
			while(count<=number){
				int divisor = 2;
				boolean prime = true;
				
				while(divisor <= Math.sqrt(count)){
					
					if (count % divisor == 0) {
					prime = false;
					break;
					}
					divisor = divisor + 1;
				}
				
				if(prime){
						System.out.println(count);
					
				}
				count = count + 1;
			}
		}
		
	}
