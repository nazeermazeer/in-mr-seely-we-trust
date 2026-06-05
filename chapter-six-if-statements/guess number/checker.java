import java.util.Random;

public class checker{
    int myguess, answer;
    Random myrandom = new Random();
    
    public void setguess(int guess){
        myguess = guess;
        answer = myrandom.nextInt(10) + 1;
    }
    
    public String getmessage(){
        if(myguess > 10 || myguess < 0){
            return "Come back when you can input a number between 1 to 10!";
        }
        else if(myguess == answer){
            return "You guessed it! Good Boy!";
        }
        else{
            return "You didn't guess it. Bummer. The number was " + answer;
        }
    }
}