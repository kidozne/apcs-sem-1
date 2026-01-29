package pkg;
import java.util.Scanner;
import java.util.Random;


public class Map {
	int [][] map;		// 2D Array as a visual representation of the map
	int treasureX;		// Hidden treasure location X coordinate
	int treasureY;		// Hidden treasure location Y coordinate
	int posX;			// Current X position of the player
	int posY;
	int rows;
	int columns;
	int oldx;
	int oldy;// Current Y position of the player

	/*
		Initialize the 2D array map with row and column lengths.
		Initialize starting location as 0,0 including the starting map value of 2 for current location.
		Call generateTreasure to create a treasure location.
	*/
	public Map(int row, int column){
		posX=0;
		posY=0;
		
		rows = row;
		columns = column;
		map = new int[column][row];
		for(row = 0; row<map.length; row++){
			for(column = 0; column<map[0].length; column++){
				map[row][column]= 0;
			}
		}
		map[posX][posY]=2;
	}

	/*
		Generate and X and Y coordinate of the treasure given the size of the map
	*/
	public void generateTreasure(){
		treasureX = (int)Math.random()*rows+1;
		treasureY = (int)Math.random()*columns+1;
		
		

	}

	/*
		The position of the player is changed depending on a command given.
		This method should also change map values to indicate where the player is.
		Add 2 if the player is in the current location. (should also update old positons)

		Integer paramter m for move represents the below commands:
		1 - up
		2 - down
		3 - left
		4 - right
		5 - left up
		6 - right up
		7 - left down
		8 - right down

		Returns true if the player location was moved correctly
		Returns false if the player choose an invalid location
	*/
	public boolean move(int m){
		if(m==1 && posX-1>=0){ //UP
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX=posX-1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==1 && posY+1<0){
			return false;	
		}
		//DOWN
		if(m==2 && posX+1<map[0].length+1){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX=posX+1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==2 && posX+1>map[0].length+1){
			return false;	
		}
		//LEFT
		if(m==3 && posY-1>=0){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posY=posY-1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==3 && posY-1<0){
			return false;	
		}
		//RIGHT
		if(m==4 && posY+1<map.length+1){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posY=posY+1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==4 && posY+1>=map.length+1){
			return false;	
		}
		//LEFT UP
		if(m==5 && posY-1>=0 && posX-1>=0){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX = posX-1;
			posY=posY-1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==5 && posY-1<0 && posX-1<0){
			return false;	
		}
		//RIGHT UP
		if(m==6 && posY+1<map.length+1 && posX-1>=0){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX=posX-1;
			posY=posY+1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==6 && posY+1>=map.length+1 && posX-1<0){
			return false;	
		}
		//LEFT DOWN
		if(m==7 && posY-1>=0 && posX+1<=map[0].length){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX = posX+1;
			posY=posY-1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==7 && posY-1<0 && posX+1>map[0].length){
			return false;	
		}
		//RIGHT DOWN
		if(m==8 && posY+1<=map.length && posX+1<=map[0].length){
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX = posX+1;
			posY=posY+1;
			if(map[posX][posY]==1){
				map[posX][posY] = 3;
			}
			else{
				map[posX][posY] = 2;
			}
			return true;
			
		}
		else if(m==8 && posY+1>map[0].length && posX+1>map[0].length){
			return false;	
		}
	return true;
	// Dummy value to make work
	}

	/*
		Given 2 integer parameters, check validity of location and move the current positon.
		This method should also change map values to indicate where the player is.
		Add 2 if the player is in the current location. (should also update old positons)

		Returns true if the player location was moved correctly
		Returns false if the player choose an invalid location
	*/
	public boolean move(int row, int col){
		if((row<0)||(row>rows)||(col<0)|| (col>columns)){
			return false;
		}
		else{
			if(map[posX][posY]==3){
				map[posX][posY] = 1;
			}
			else{
				map[posX][posY] = 0;
			}
			posX=row;
			posY=col;
			map[posX][posY]=2;
			return true;
		}

			// Dummy value to make work
	}

	/*
		This method checks for treasure!
		Check the current position of the player
		Adding 1 indicates that the spot has been searched for treasure.
			Only check unchecked spots.
		Returns true if treasure was found, false otherwise.
	*/
	public boolean dig(){
		
		if(posX!=treasureX && posY!=treasureY){
			map[posX][posY] = 3;
			return false;
		}
		else{
			printTreasureLoc();
			return true;
		}
		
	// Dummy value to make work
	}

	/*
		This method prints the location of the treasure.
		Set the map value of the treasure to 7 (7 is the lucky number!)
		Print where the treasure was
		Call printMap()
	*/
	public void printTreasureLoc(){
		map[treasureX][treasureY] = 5;
		printMap();
	}

	/*
		Print the entire map of the 2D array.
	*/
	public void printMap(){
		for(int i = 0; i<map.length; i++){
			for(int z = 0; z<map[0].length; z++){
				System.out.print(map[i][z]+ " ");
			}
			System.out.println();
		}

	}

}
