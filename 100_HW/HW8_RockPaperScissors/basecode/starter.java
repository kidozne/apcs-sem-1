/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rock = 1;
        int paper = 2;
        int scissors = 3;
        int onewin = 0;
        int twowin = 0;
        int ties = 0;
        int robot = (int)(Math.random()*3+1);
        int otherrobot = (int)(Math.random()*3+1);
    while(true){
        System.out.println("Would you like to play the computer? (yes/no/done)");
        String first = sc.nextLine();
        
        if((first.equals("yes"))||(first.equals("Yes"))){
            System.out.println("--------------------------------------------------------------");
            System.out.println("Please enter rock/paper/scissors:");
            String second = sc.nextLine();
                if((second.equals("rock"))&&(robot==3)){
                    System.out.println("You won!");
                    System.out.println();
                }
                else if((second.equals("rock"))&&(robot==2)){
                    System.out.println("You lost!");
                    System.out.println();
                }
                else if((second.equals("rock"))&&(robot==1)){
                    System.out.println("You tied!");
                    System.out.println();
                }
                else if((second.equals("scissors"))&&(robot==3)){
                    System.out.println("You tied!");
                    System.out.println();
                }
                else if((second.equals("scissors"))&&(robot==2)){
                    System.out.println("You won!");
                    System.out.println();
                }
                else if((second.equals("scissors"))&&(robot==1)){
                    System.out.println("You lost!");
                    System.out.println();
                }
                else if((second.equals("paper"))&&(robot==3)){
                    System.out.println("You lost!");
                    System.out.println();
                }
                else if((second.equals("paper"))&&(robot==2)){
                    System.out.println("You tied!");
                    System.out.println();
                }
                else if((second.equals("paper"))&&(robot==1)){
                    System.out.println("You won!");
                    System.out.println();
                }
                else{
                    System.out.println("Choose rock/paper/scissors");
                }
            }
        else if((first.equals("No"))||(first.equals("no"))){
            
            System.out.println("--------------------------------------------------------------");
            System.out.println("How many times would you like the computer to play itself?");
            int itself = sc.nextInt();
            while(itself>0){
                robot = (int)(Math.random()*3+1);
                otherrobot = (int)(Math.random()*3+1);
                if(robot==otherrobot){
                    ties++;
                }
                else if((robot==1)&&(otherrobot==2)){
                    twowin++;
                }
                else if((robot==3)&&(otherrobot==1)){
                    twowin++;
                }
                else if((robot==2)&&(otherrobot==3)){
                    twowin++;
                }
                else{
                    onewin++;
                }
                
                itself--;
            }
            System.out.println("Player One wins: "+onewin);
            System.out.println("Player Two wins: "+twowin);
            System.out.println("Ties: "+ties);
            break;
        }
        else if((first.equals("done"))||(first.equals("Done"))){
            System.out.println("--------------------------------------------------------------");
            System.out.println("Thanks for playing!");
            break;
        }
        else{
            System.out.println("You typed an invalid input!");
        }
    }
    }
}
