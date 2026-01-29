/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many rows would you like for your 2D arrays");
		int rows = sc.nextInt();
		System.out.println("How many columns would you like for your 2D arrays");
		int columns = sc.nextInt();
		int [][] arr = new int[rows][columns];
		for(int i = 0; i<arr.length; i++){
			for(int z = 0; z<arr[0].length; z++){
				int random = (int)(Math.random()*10+1);
				arr[i][z]= random;
				System.out.print(arr[i][z]+ " ");
			}
			System.out.println();
		}
		System.out.println("What row would you like to get the average of?");
		int rowavg = sc.nextInt();
		int avg = 0;
		int totalavg = 0;
		for(int x = 0; x<arr.length; x++){
			avg = (arr[rowavg][x] + avg);
		}
		for(int d = 0; d<arr.length; d++){
			for(int s = 0; s<arr[0].length; s++){
			totalavg = (arr[d][s] + totalavg);
			}
		}
		avg = avg/(arr.length+arr[0].length);
		totalavg = totalavg/(arr.length+arr[0].length);
		System.out.println("The row average is "+avg);
		System.out.println("The 2D array average is "+ totalavg);
	
		
	}
}
