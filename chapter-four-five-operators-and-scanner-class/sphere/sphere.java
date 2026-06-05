public class sphere{
    int myradius;
    double volume, surfacearea;
    
    public void setdimensions(int radius){
        myradius = radius;
        
        volume = 4.0/3.0 * Math.PI * Math.pow(radius, 3);
        surfacearea = 4 * Math.PI * Math.pow(radius, 2);
    }
    
    public double getsurfacearea(){
        return surfacearea;
    }
    
    
    public double getvolume(){
        return volume;
    }
}