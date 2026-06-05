public class softwaresales{
    int myunitssold, discount, totalcost;
    public void setunitssold(int unitssold){
        myunitssold = unitssold;
    }
    public void setdiscount(){
        if(myunitssold >= 100){
            discount = 50;
        }
        else if(myunitssold >= 40){
            discount = 40;
        }
        else if (myunitssold >= 30){
            discount = 30;
        }
        else if (myunitssold >= 20){
            discount = 20;
        }
    }
    public void settotalcost(){
        totalcost = (myunitssold * 99) * (1 - (discount / 100));
    }
    
    public int getdiscount(){
        return discount;
    }
    
    public double gettotalcost(){
        return totalcost;
    }
    
}