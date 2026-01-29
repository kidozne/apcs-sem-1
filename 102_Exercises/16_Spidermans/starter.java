/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Spiderman raffi = new Spiderman();
		raffi.setAge(67);
		raffi.setActor("raffi aveti");
		raffi.setVillain("water");
		raffi.getActor();
		raffi.getAge();
		raffi.getVillain();
		System.out.println();
		
		Spiderman tobey = new Spiderman();
		tobey.setAge(48);
		tobey.setActor("Tobey Maguire");
		tobey.setVillain("Green Goblin");
		tobey.getActor();
		tobey.getAge();
		tobey.getVillain();
		System.out.println();
		
		Spiderman andrew = new Spiderman();
		andrew.setAge(40);
		andrew.setActor("Andrew Garfield");
		andrew.setVillain("Electro");
		andrew.getActor();
		andrew.getAge();
		andrew.getVillain();
		System.out.println();
		
		Spiderman tom = new Spiderman();
		tom.setAge(27);
		tom.setActor("Tom Holland");
		tom.setVillain("The Vulture");
		tom.getActor();
		tom.getAge();
		tom.getVillain();
		tom.fight();
		tom.printArt();
		
	}
}
