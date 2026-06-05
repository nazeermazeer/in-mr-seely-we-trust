public class stats {
    int score = 69;
    int lives = 3;
    int kills = 3409;
    Boolean again = true;
    Boolean shields = true;
    double entemp = 69.420;
    
    public void displaystats(){
        System.out.println("Score: " + score);
        System.out.println("Lives: " + lives);
        System.out.println("Alien Kills: " + kills);
        System.out.println("Play Again? " + again);
        System.out.println("Shields Up? " + shields);
        System.out.println("Engine Temp: " + entemp);
    }
}