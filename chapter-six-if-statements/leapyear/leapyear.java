public class leapyear{
    int myyear;
    boolean leapyear;
    public void setleapyear(int year){
        myyear = year;
        
        if ((myyear % 4) == 0){
            if ((myyear % 100) == 0){
                leapyear = false;
            }
            else{
                leapyear = true;
            }
        }
        if ((myyear % 100) == 0){
            if (myyear % 400 == 0){
                leapyear = true;
            }
            else{
                leapyear = false;
            }
        }
    }
    public boolean getleapyear(){
        return leapyear;
    }
}