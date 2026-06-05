public class landcalculation{
    final int ACRE = 43560;
    double totacres, mytotsqft;
    
    public void setnumacres(int totsqft){
        mytotsqft = totsqft;
        
        totacres = (double)mytotsqft / ACRE;
    }
    
    public double getnumacres(){
        return totacres;
    }
}