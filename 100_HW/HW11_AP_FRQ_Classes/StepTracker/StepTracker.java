public class StepTracker{
    private int steps;
    private int activedays;
    private int days;
    
public StepTracker(int steps){
    this.steps = steps;
    if(steps>=10000){
        activedays = activedays + 1;
        days = days + 1;
    }
    else{
        days = days + 1;
    }
}
public void addDailySteps(int steps){
    if(steps>=10000){
        activedays = activedays + 1;
        days = days + 1;
    }
    else{
        days = days + 1;
    }
    this.steps = this.steps + steps;
}
public int activeDays(){
    return activedays;
}
public double averageSteps(){
    return (steps/days);
}

    
    
    
    
}