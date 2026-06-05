public class calcaverage{
    
    double average;
    int mynum1, mynum2, mynum3;
    
    public void setaverage(int num1, int num2, int num3){
        mynum1 = num1;
        mynum2 = num2;
        mynum3 = num3;
        
        average = (mynum1 + mynum2 + mynum3) / 3;
    }
    
    public double getaverage(){
        return average;
    }
    
}