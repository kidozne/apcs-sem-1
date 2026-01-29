import java.util.*;

public class RunningAverage{
    private int count;
    private double average;
    public RunningAverage(){
        count = 0;
        average = 0.0;
    }
    public void updateAverage(double newVal){
        count = count + 1;
        average = ((count*average) + newVal)/count;
    }

    public int processNewRatings(int num){
        int returnvalue;
        while(num){
            if(getNewRating()>=0.0){
                returnvalue = returnvalue + 1;
                updateAverage(getNewRating());
                num = num - 1;
            }
            else{
                num = num - 1;
                return;
            }
        }
        System.out.println(returnvalue);
    }
    public double getNewRating(){
        return ((Math.random()*-5)+10);
    }
}
