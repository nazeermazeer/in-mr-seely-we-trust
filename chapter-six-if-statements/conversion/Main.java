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
		
		currency mycurrency = new currency();
		
		System.out.println("Please enter your dollar amount:");
		int dollars = myscanner.nextInt();
		
		System.out.println("Please enter the currency type to convert to:");
		System.out.println("[E] Euros");
	    System.out.println("[J] Japanese Yen");
		System.out.println("[C] Chinese Yuan Renminbi");
		System.out.println("[G] Ounce Of Gold");
		
		myscanner.nextLine();
		String currencytype = myscanner.nextLine();
		
		mycurrency.setconversion(dollars, currencytype);
		
		System.out.println(mycurrency.getconversion());

	}
}
