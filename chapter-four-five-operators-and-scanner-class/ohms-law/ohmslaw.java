public class ohmslaw {
    double myvolts, myresistance, mycurrent;
    
    public void setamps(double volts, double resistance) {
        myvolts = volts;
        myresistance = resistance;
        mycurrent = myvolts / myresistance;
    }
    
    public double getamps() {
        return mycurrent;
    }
}