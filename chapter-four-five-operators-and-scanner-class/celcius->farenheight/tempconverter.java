public class tempconverter {
    double mycelcius, farenheight;
    
    public void setfarenheight(double celcius){
        mycelcius = celcius;
        farenheight = mycelcius * (9.0/5.0) + 32;
    }
    
    public double getfarenheight(){
        return farenheight;
    }
}