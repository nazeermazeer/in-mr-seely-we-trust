public class Employee{
    String name = "John Doe";
    int number = 67;
    double pay = 6.9420;
    Boolean excecutive = false;
    char gender = 't';
    
    public void displayemployeeinfo(){
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Number: " + number);
        System.out.println("Hourly Wage: " + pay);
        System.out.println("Excecutive? " + excecutive);
        System.out.println("Gender: " + gender);
    }
    
}