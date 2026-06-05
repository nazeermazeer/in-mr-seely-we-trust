public class calculator{
    double mynum1, mynum2, sum, diff, product;

    public void setnumbers(double num1, double num2){
        mynum1 = num1;
        mynum2 = num2;
        
        sum = mynum1 + mynum2;
        diff = mynum1 - mynum2;
        product = mynum1 * mynum2;
    }
    
    public double getsum(){
        return sum;
    }
    
    public double getdiff(){
        return diff;
    }
    
    public double getproduct(){
        return product;
    }
}