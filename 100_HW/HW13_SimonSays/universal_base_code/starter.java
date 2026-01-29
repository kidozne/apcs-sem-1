/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        String word = " ";
        String word1 = " ";
        String word2 = " ";
        int wordamount = 0;
        int amount = 1;
        int number = 1;
        String [] arr = new String[amount];
        String [] ansarr = new String[amount];
        word = getColorWord();
        arr[wordamount] = getColorWord();
        if(diff == 1){
            while(true){
            System.out.println("-----------------------------\n Memorize This!");
            System.out.println(word);
            for(int i = 0; i<amount; i++){
                if(number>0){
                System.out.println(getColorWord());
                number--;
                }
            }
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println("-----------------------------");
            delay(5);
            for(int i = 0; i<15; i++){
            System.out.println();
            }
            System.out.println("Please enter the WORDS that you saw on separate lines!");
            
            for(int i = 0; i<amount; i++){
                ansarr[i] = sc.nextLine();
                
                
            }
            boolean correct = true;
                for (int i = 0; i < amount; i++) {
                    if (!ansarr[i].equals(word)) {
                        correct = false;
                    }
                }
            if(correct){
                    System.out.println("You got it! Onto the next level!");
                } 
            else{
                    System.out.println("You got it wrong! Try again!");
                    System.out.println("WORDS: " + word);
                    break;
                }
            }               
            
            number++;
            amount++;
            wordamount = 0;
            }
            /*
                Difficulty level 1:
                    The user will receive a series of colors as words (ex. "Red", "Blue", "Green", etc.)
                    The user must type in the colors in the correct order

                1. The game should repeat until the player loses
                2. Each round, a new set of words is generated. The game starts at 1 word and adds one more word each round.
                    - All words should be randomly chosen and stored to be checked later
                    - Print each word when generated for the user to start to memorize
                3. Tell the user to memorize the phrase then start the count down of 5 seconds
                4. After the delay, print a bunch of new lines to clear the screen
                5. Prompt the user to type in each color one at a time
                    - Take in as many inputs as there words generated
                    - Check all words against the generated list of words
                    - ALL words should be taken in, THEN you can tell the user if they lost
                    - This means checking and keeping track of if they lost or not
                6. Once all inputs are taken in 
                    - Tell the user if they lost or won
                    - If they lost, print out the correct series of colors and end the game
                    - If they won, start a new round with one more word (start back at step 1)
            */


        else if(diff == 2){
            /*
                Difficulty level 2:
                    This should act the same as difficulty level 1 with the following changes:
                    The user will receive a series of colors as words AND as text color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text or as a color
                    The user must type in the colors in the correct order by either text or text color
                    Both the text words and the text colors should be stored to be checked later
            */


        }
        else if(diff == 3){
            /*
                Difficulty level 3:
                    This should act the same as difficulty level 2 with the following changes:
                    The user will receive a series of colors as words, as text color, and as background color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text, as a color, or as background color
                    The user must type in the colors in the correct order
                    All of the text words, the text colors and the background colors should be stored to be checked later
            */
        

        }
        else{
            System.out.println("Wrong number, try again.");
        }
	}
    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
    }
