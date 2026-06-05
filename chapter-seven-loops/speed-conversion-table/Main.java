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
		speedconversiontable myspeedconversiontable = new speedconversiontable();
		
		System.out.println("Enter the starting kilometers per hour");
		int startkph = myscanner.nextInt();
		
		System.out.println("Enter the ending kilometers per hour: ");
		int endkph = myscanner.nextInt();
		
		myspeedconversiontable.displaytable(startkph, endkph);
	}
}
