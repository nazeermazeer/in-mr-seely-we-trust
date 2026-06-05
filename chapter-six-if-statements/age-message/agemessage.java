public class agemessage{
    String message;
    int myage;
    public void setmessage(int age){
        myage = age;
        
        if (myage < 18){
            message = "Youth is a wonderful thing. Enjoy";
        }
        else{
            message = "Age is just a state of mind.";
        }
    }
    
    public String getmessage(){
        return message;
    }
}