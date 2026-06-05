import java.util.Random;

public class snakeeyescounter{
    int rollcount, total, dice1, dice2;
    
    public void play(){
        rollcount = 0;
        total = 0;
        
        while(total != 2){
            dice1 = (int)(Math.random() * 6) + 1;
            dice2 = (int)(Math.random() * 6) + 1;
            
            total = dice1 + dice2;
            
            System.out.println("DIce 1: " + dice1 + " Dice 2: " + dice2);
            rollcount++;
        }
    }
    
    public int getrollcount(){
        return rollcount;
    }
}