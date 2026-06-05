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
		tempconverter mytempconverter = new tempconverter();
		
		System.out.println("INPUT IN YOUR TEMPERATURE IN CELCIUS TO BE CONVERTED TO FARENHEIGHT IN THE LINE BELOW:");
		double celcius = myscanner.nextDouble();
		
		mytempconverter.setfarenheight(celcius);
		
		System.out.println("YOUR CONVERTED TEMPERATURE FROM CELCIUS TO FARENHEIGHT IS AS FOLLOWS:" + mytempconverter.getfarenheight());
	}
}
