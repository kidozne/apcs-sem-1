/*
    Lecture note example - Random!!
*/

class LectureRandom{
   public static void main(String args[]) {
    System.out.println(Math.random()*5);
    System.out.println(Math.random()*20 + 15);
    System.out.println(Math.random()*(15235-5234)+5234);
    int a =(int)(Math.random()*50+30);
    int b = (int)(Math.random()*50+90);
    int c = (int)(Math.random()*(b-a)+a);
    System.out.println(c);
    
   }
	}
