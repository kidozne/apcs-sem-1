/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Slot Machine Rules: ");
		System.out.println("1. Each player starts with $100.");
		System.out.println("2. Input a wager less than your total amount of money.");
		System.out.println("3. The slot machine will roll 3 numbers from 1 to 10.");
		System.out.println("   a. If two numbers match, you double your money.");
		System.out.println("   b. If three numbers match, you triple your money.");
		System.out.println("   c. If none match, you lose your money.");
			
		int money = 100;
		
		while(money>0){
			System.out.println("--------------------------------------------------");
			System.out.println("Would you like to play the slots? (Yes/yes/Y/y/No/no/N/n) : ");
			String answer = sc.nextLine();
			
			if((answer.equals("Yes"))||(answer.equals("yes"))||(answer.equals("Y"))||(answer.equals("y"))){
				System.out.println("You have $"+money+". How much would you like to wager?");
				int wager = sc.nextInt();
			
				int x = (int)(Math.random()*10+1);
				int y = (int)(Math.random()*10+1);
				int z = (int)(Math.random()*10+1);
				System.out.println("Great! Let's Play!");
				System.out.println("Your rolls are:");
				System.out.println("-------------------");
				
				System.out.println(x + " | " + y + " | " + z);
				System.out.println("-------------------");
			
				if(x==y && x==z){
					money = money + (wager*2);
					System.out.println("JACKPOT! You're wager has now been tripled!");
					System.out.println("You now have $"+money);
				}
					else if((x==y)||(x==z)||(y==z)){
						money = money + (wager);
						System.out.println("You won! You're wager has now been doubled!");
						System.out.println("You now have $"+ money);
					}
						else{
							money = money-wager;
							System.out.println("Didn't win this time, better luck next time!");
							System.out.println("You now have $"+money);
						}
				
				}
					if((answer.equals("No"))||(answer.equals("no"))||(answer.equals("N"))||(answer.equals("n"))){
					System.out.println("Sad to see you go! You still have $"+money+" left. Come again soon! Thanks!");
						break;
				}
				}
			
				if(money<=0){
			System.out.println("---------------------");
			System.out.println("You've run out of money! Thanks for coming! Come back soon!");
			}
		}
		
		}