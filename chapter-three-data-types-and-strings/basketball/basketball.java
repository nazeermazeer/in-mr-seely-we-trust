public class basketball{
    String name = "Him";
    int number = 67;
    int average = 0;
    Boolean halloffame = false;
    Boolean isinjured = false;
    
    public void displayplayerinfo(){
        System.out.println("Player Name: " + name);
        System.out.println("Player Number: " + number);
        System.out.println("Average Points per game: " + average);
        System.out.println("Hall of Fame? " + halloffame);
        System.out.println("Is Injured? " + isinjured);
    }
}