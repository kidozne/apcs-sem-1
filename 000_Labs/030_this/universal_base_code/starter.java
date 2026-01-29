/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		// Your code goes below here
		int randage = (int)(Math.random()*100);
		int duplicates = 0;
		PooleDwarf test = new PooleDwarf(randName(), randage);
		PooleDwarf redbull = new PooleDwarf(randName(), randage);
		PooleDwarf andrew = new PooleDwarf(randName(), randage);
		PooleDwarf enzo = new PooleDwarf(randName(), randage);
		PooleDwarf andrewbutolder = new PooleDwarf(randName(), randage);
		PooleDwarf calculator = new PooleDwarf(randName(), randage);
		PooleDwarf hello = new PooleDwarf(randName(), randage);
		
		if(test.isSameName(redbull.getName())){
			duplicates = duplicates + 1;
		}
		if(test.isSameName(andrew.getName())){
			duplicates = duplicates + 1;
		}
		if(test.isSameName(enzo.getName())){
			duplicates = duplicates + 1;
		}
		if(test.isSameName(andrewbutolder.getName())){
			duplicates = duplicates + 1;
		}
		if(test.isSameName(calculator.getName())){
			duplicates = duplicates + 1;
		}
		if(test.isSameName(hello.getName())){
			duplicates = duplicates + 1;
		}
		
		System.out.println(test + " was the name with "+duplicates+" matches!");
		
		
		
		
		
		
		
	}
}
