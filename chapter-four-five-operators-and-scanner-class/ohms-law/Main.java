/******************************************************************************

Welcome to GDB Online.
  GDB online is an online compiler and debugger tool for C, C++, Python, PHP, Ruby, 
  C#, OCaml, VB, Perl, Swift, Prolog, Javascript, Pascal, COBOL, HTML, CSS, JS
  Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myscanner = new Scanner(System.in);
        
        ohmslaw myohmslaw = new ohmslaw();
        
        System.out.println("hey nerd! what are the volts?");
        double volts = myscanner.nextDouble();
        
        System.out.println("continue yapping. what are the resistance?");
        double resistance = myscanner.nextDouble();
        
        myohmslaw.setamps(volts, resistance);
        
        System.out.println("Voltage: " + volts);
        System.out.println("resistance" + resistance);
        System.out.println("Current: " + myohmslaw.getamps());
    }
}