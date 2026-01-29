/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Would you like to see an animal, object, or face?");
	 String answer = sc.nextLine();
	 
	if((answer.equals("animal"))||(answer.equals("Animal"))){
		System.out.println("         _//");
		System.out.println("        /. .\\ ");
		System.out.println("       \\ \\/ /");
		System.out.println("     ___/    \\");
		System.out.println("     \\        |");
		System.out.println("      \\       /");
		System.out.println("       \\_____/");
		System.out.println("          |  |");
		System.out.println("");
	}
	else if ((answer.equals("object"))||(answer.equals("Object"))){
		System.out.println("    ____________        ____________________");
		System.out.println("    |                                      /");
		System.out.println("    |                                     /");
		System.out.println("    |                                    /");
		System.out.println("    |                                   /");
		System.out.println("    |                                  /");
		System.out.println("    |___________                      /");
		System.out.println("    |           |                    /");
		System.out.println("    |           |                   /");
		System.out.println("    |           |                  /");
		System.out.println("    |___________|                 /");
	}
	else if((answer.equals("face"))||(answer.equals("Face"))){
		System.out.println("        ___________			");
		System.out.println("       /           \\		");
		System.out.println("      /	   O   O    \\		");
		System.out.println("      |               |		 ");
		System.out.println("      |       ..      |		 ");
		System.out.println("      \\              /		");
		System.out.println("       \\   \\___/    /		 ");
		System.out.println("        \\__________/		 ");
	}
	else{
		System.out.println("rerun it go pick something i actually said genius");
	}
}
}