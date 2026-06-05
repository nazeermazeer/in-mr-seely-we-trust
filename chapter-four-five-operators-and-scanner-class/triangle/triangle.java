public class triangle{
    int mysidea, mysideb, mysidec;
    double half, area;
    public void setarea(int sidea, int sideb, int sidec){
        mysidea = sidea;
        mysideb = sideb;
        mysidec = sidec;
        
        half = (sidea + sideb + sidec) / 2;
        
        area = Math.sqrt(half * (half - sidea) * (half - sideb) * (half - sidec));
    }
    public double getarea(){
        return area;
    }
}