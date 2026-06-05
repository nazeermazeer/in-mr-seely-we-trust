public class odds{
    int mynumber;
    String status;
    public void setodd(int number){
        mynumber = number;
        
        if((mynumber % 2) == 0){
            status = "even";
        }
        else{
            status = "odd";
        }
    }
    public String getodd(){
        return status;
    }
}