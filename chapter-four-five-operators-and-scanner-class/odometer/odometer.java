public class odometer{
    double mystart, myfinish, mygasoline, mpg;
    
    public void settotal(double start, double finish, double gasoline){
        mystart = start;
        myfinish = finish;
        mygasoline = gasoline;
        
        mpg = (myfinish - mystart) / mygasoline;
    }
    
    public double gettotal(){
        return mpg;
    }
}