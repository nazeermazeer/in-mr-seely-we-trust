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
		largestandsmallestnumber  mylargestandsmallestnumber = new largestandsmallestnumber();
		
		char again = 'n';
		int number = 0;
		
		do{
		    System.out.println("Enter a number:");
		    number = myscanner.nextInt();
		    
		    mylargestandsmallestnumber.setlargestandsmallest(number);
		    
		    System.out.println("Do you want to enter another number? y-yes or n-no");
		    again = myscanner.next().charAt(0);
		}while(again =='y');
		
		System.out.println("Largest Number: " + mylargestandsmallestnumber.getlargest());
		System.out.println("Smallest Number: " + mylargestandsmallestnumber.getsmallest());
	}
}
