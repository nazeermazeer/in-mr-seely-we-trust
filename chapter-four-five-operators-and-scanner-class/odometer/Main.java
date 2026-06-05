/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner myscanner = new Scanner(System.in);
		
		odometer myodometer = new odometer();
		
		System.out.println("Odometer starting value, please");
		double start = myscanner.nextDouble();
		
		System.out.println("Odometer finishing value, please");
		double finish = myscanner.nextDouble();
		
		System.out.println("Gasoline Amount, please");
		double gasoline = myscanner.nextDouble();
		
		myodometer.settotal(start, finish, gasoline);
		
		System.out.println("Total Gasoline Used: " + myodometer.gettotal());
	}
}
