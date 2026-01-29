/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard [] arrwi = new Wizard[100];
		Warrior [] arrwa = new Warrior[100];
		int e = 0;
		int r = 0;
		int left = 0;

		for(int i = 0; i<arrwi.length; i++){
			arrwi[i]= new Wizard;
		}
		for(int i = 0; i<arrwa.length; i++){
			arrwa[i]= new Warrior;
		}
		while(!arrwi[99].isDead() && !arrwa[99].isDead()){
			if(arrwi[e].isDead()){
				e++;
			}
			arrwi[e].attack(arrwa[r]);
			if(arrwa[99].isDead()){
				break;
			}
			if(arrwa[r].isDead()){
				r++;
			}
			arrwa[r].attack(arrwi[e]);
		}
		if(arrwa[99].isDead()){
			for(int number = 0; number<arrwi.length; number++){
				if(!arrwi[number].isDead()){
					left++;
				}
			}
			System.out.println("Wizards won with "+ left +" wizards left.");
		}
		if(arrwi[99].isDead()){
			for(int number = 0; number<arrwa.length; number++){
				if(!arrwa[number].isDead()){
					left++;
				}
			}
			System.out.println("Warriors won with "+ left +" warriors left.");
		}
		
	}
}
