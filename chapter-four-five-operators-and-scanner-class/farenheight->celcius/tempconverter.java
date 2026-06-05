public class tempconverter {
    double celcius, myfarenheight;
    
    public void setcelcius(double farenheight){
        myfarenheight = farenheight;
        celcius = (farenheight - 32) * (5.0 / 9.0);
    }
    
    public double getcelcius(){
        return celcius;
    }
}