package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?
	

	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	public void defaultt(){
		actor = "Unknown";
		age = 0;
		villain = "Unknown";
	}										//Actor - Unknown, Age - 0, Villain - Unknown
	public void defaultt(String act){
		actor = act;
	}
	public void defaultt(int ag){
		age = ag;
	}
	public void defaultt(String act, int ag){
		actor = act;
		age = ag;
		villain = "Unknown";
	}
	public void defaulttt(String act, int ag, String vill){
		actor = act;
		age = ag;
		villain = vill;
	}
	// String Actor constructor! 			Age - 0, Villain Unknown 
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	// String Actor, int Age constructor! 	Villain Unknown
	// String Actor, int Age, String Villain constructor!		
	
	// ---------------------------------------
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	public void setAge(int ag){
		age = ag;
		return;
	}
	public void getAge(){
		System.out.println(age);
	}
	public void setActor(String act){
		actor = act;
		return;
	}
	public void getActor(){
		System.out.println(actor);
	}
	public void setVillain(String vill){
		villain = vill;
		return;
	}
	public void getVillain(){
		System.out.println(villain);
	}


	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){	// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
