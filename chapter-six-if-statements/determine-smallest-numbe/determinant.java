public class determinant{
    int mynum1, mynum2, mynum3, biggest;
    
    public void setdeterminant(int num1, int num2, int num3){
        mynum1 = num1;
        mynum2 = num2;
        mynum3 = num3;
        
        if(num1 < num2){
            if (num1 < num3){
                biggest = 1;
            }
        }
        if(num2 < num1){
            if (num2 < num3){
                biggest = 2;
            }
        }
        if(num3 < num1){
            if (num3 < num2){
                biggest = 3;
            }
        }
    }
    
    public int getnumberorder(){
        return biggest;
    }
    
    public int getnumbervalue(){
        if(biggest == 1){
            return mynum1;
        }
        if(biggest == 2){
            return mynum2;
        }
        else{
            return mynum3;
        }
    }
    
}