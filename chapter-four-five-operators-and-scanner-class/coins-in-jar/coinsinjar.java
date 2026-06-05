public class coinsinjar {
    
    final double quarter = 0.25, dime = 0.10, nickel = 0.05, pennies = 0.01;
    
    double  mynumquarters, mynumdimes, mynumnickels, mynumpennies, totdollars;
    
    public void setnumquarters(int numquarters){
        mynumquarters = numquarters;
    }
    
    public void setnumdimes(int numdimes){
        mynumdimes = numdimes;
    }
    
    public void setnumnickels(int numnickels){
        mynumnickels = numnickels;
    }
    
    public void setnumpennies(int numpennies){
        mynumpennies = numpennies;
    }
    
    public void settotdollaramount(){
        totdollars = (quarter * mynumquarters) + (dime * mynumdimes) + (nickel * mynumnickels) + (pennies * mynumpennies);
    }
    
    public double  gettotdollaramount(){
        return totdollars;
    }
}