/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner myscanner = new Scanner(System.in);
        
        paycheck mypaycheck = new paycheck();
        
        System.out.println("Please enter your hourly wage:");
        double hourlywage = myscanner.nextDouble();
        
        System.out.println("Please enter the total amount of hours you worked for the week:");
        double hoursworked = myscanner.nextDouble();
        
        mypaycheck.setpay(hourlywage, hoursworked);
        
        System.out.println("The total amount you will be paid is: $" + mypaycheck.getpay());
    }
}
