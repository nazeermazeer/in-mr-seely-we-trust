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
	    determinant mydeterminant = new determinant();
	    
		System.out.println("Please Enter Num1:");
		int num1 = myscanner.nextInt();
		
		System.out.println("Please enter Num2:");
		int num2 = myscanner.nextInt();
		
		System.out.println("Please enter Num3:");
		int num3 = myscanner.nextInt();
		
		mydeterminant.setdeterminant(num1, num2, num3);
		
		System.out.println("Number " + mydeterminant.getnumberorder() + " was the smallest");
		System.out.println("The value is " + mydeterminant.getnumbervalue());
	}
}
