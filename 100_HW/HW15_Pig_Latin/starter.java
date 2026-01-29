/*
   * Author:
   * Date:
   * Collaborator(s):
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a sentence: ");
		String sentence = sc.nextLine();
		String word = " ";
		String letter = " ";
		String second = " ";
		
		while(true){
			int i = sentence.indexOf(" ");
			word = sentence.substring(0, i);
			letter = word.substring(0, 1);
			second = word.substring(1, 2);
			if(sentence.length()<=1){
				System.out.println(word+"-way");
				break;
			}
			
			if(letter.equals("a")||letter.equals("e")||letter.equals("i")||letter.equals("o")||letter.equals("u")){
				System.out.print(word+ "-way ");
				break;
			}
			
			while((letter!="a")||(letter!="e")||(letter!="i")||(letter!="o")||(letter!="u")){
				if(second.equals("a")||second.equals("e")||second.equals("i")||second.equals("o")||second.equals("u")){
					word = word.substring(1, word.length());
					System.out.print(word + "-"+letter+"ay" +" ");
					break;
				}
				else{
					word = word.substring(2, word.length());
					System.out.print(word + "-"+letter+second+"ay" +" ");
					break;
				}
			}
			sentence = sentence.substring(i+ 1, sentence.length());
		
			
		}
		
			letter = sentence.substring(0, 1);
			second = sentence.substring(1, 2);
				if(letter.equals("a")||letter.equals("e")||letter.equals("i")||letter.equals("o")||letter.equals("u")){
					System.out.print(sentence+ "-way ");
				}
				
				while((letter!="a")||(letter!="e")||(letter!="i")||(letter!="o")||(letter!="u")){
				if(second.equals("a")||second.equals("e")||second.equals("i")||second.equals("o")||second.equals("u")){
					sentence = sentence.substring(1, sentence.length());
					System.out.print(sentence + "-"+letter+"ay" +" ");
					break;
				}
				else{
					sentence = sentence.substring(2, sentence.length());
					System.out.print(sentence + "-"+letter+second+"ay" +" ");
					break;
				}
			}
			}
		
		
		
		
		
		
		
		
	}



