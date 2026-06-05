public class distance{
    int mymiles;
    double kilometers;
    
    public void setkilometers(int miles){
        mymiles = miles;
        
        kilometers = mymiles * 1.60935;
    }
    
    public double getkilometers(){
        return kilometers;
    }
}