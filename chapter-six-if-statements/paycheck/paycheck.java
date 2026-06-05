public class paycheck{
    double totpay;
    public void setpay(double hourlywage, double hoursworked){
        if(hoursworked >= 40){
            totpay = (40 * hourlywage) + ((hoursworked - 40) * hourlywage * 1.5);
        }
        else{
            totpay = hourlywage * hoursworked;
        }
    }
    
    public double getpay(){
        return totpay;
    }
}