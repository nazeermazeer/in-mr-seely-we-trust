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
		
		distance mydistance = new distance();
		
		System.out.println("int miles = ");
		int miles = myscanner.nextInt();
		
		mydistance.setkilometers(miles);
		
		System.out.println("kilometers = " + mydistance.getkilometers());
	}
}
