public class time {
    double myhours, myminutes, myseconds, totalseconds;
    
    public void settime(int hours, int minutes, int seconds){
        myhours = hours;
        myminutes = minutes;
        myseconds = seconds;
        totalseconds = (myhours * 3600) + (myminutes * 60) + myseconds;
    }
    
    public double gettime(){
        return totalseconds;
    }
}