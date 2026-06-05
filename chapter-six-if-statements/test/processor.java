public class processor{
    String myanswer, message;
    
    public void setanswer(String answer){
        myanswer = answer;
        
        if(myanswer == "y"){
            message = "You're Fired!";
        }
        else if(myanswer == "n"){
            message = "Correct.";
        }
        else{
            message = "Nonreal answer";
        }
    }
    
    public String getgrade(){
        return message;
    }
}