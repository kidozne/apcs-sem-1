/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] arr = new int[100];
		for(int i = 0; i<arr.length; i++){
			arr[i] = (int)(Math.random()* 99)+ 1;
		}
		for(int i = 0; i<arr.length; i++){
			System.out.println(arr[i]);
		}
		int min = Integer.MAX_VALUE;
		for(int i = 0; i<arr.length; i++){
			if(arr[i]<min){
				min = arr[i];
			}
		}
		int max = Integer.MIN_VALUE;
		for(int i = 0; i<arr.length; i++){
			if(arr[i]>max){
				max = arr[i];
			}
		}
		int average = 0;
		for(int i = 0; i<arr.length; i++){
			average = average + arr[i];
		}
		average = (average/arr.length);
		
		System.out.println("There are "+arr.length+" elements");
		System.out.println("The maximum of 1000 random numbers is: "+max);
		System.out.println("The minumum of 1000 random numbers is: "+min);
		System.out.println("The average of 1000 random numbers is: "+average);

		
	}
}
