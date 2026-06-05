public class card{
    int number = 67;
    String username = "blackcat69";
    double balance = 69.420;
    char business = 'n';
    char premium = 'y';
    
    public void displaycardinfo(){
        System.out.println("Credit Card Number: " + number);
        System.out.println("Username: " + username);
        System.out.println("Balance: " + balance);
        System.out.println("Business? " + business);
        System.out.println("Premium? " + premium);
    }
}