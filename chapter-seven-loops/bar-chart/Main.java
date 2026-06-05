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
		
		barchart mybarchart = new barchart();
		
		System.out.println("Enter today's sales for store 1: ");
		int sales1 = myscanner.nextInt();
		
		System.out.println("Enter today's sales for store 2: ");
		int sales2 = myscanner.nextInt();
		
		System.out.println("Enter today's sales for store 3: ");
		int sales3 = myscanner.nextInt();
		
		System.out.println("Enter today's sales for store 4: ");
		int sales4 = myscanner.nextInt();
		
		System.out.println("Enter today's sales for store 5: ");
		int sales5 = myscanner.nextInt();
		
		mybarchart.displaynumstars(sales1, sales2, sales3, sales4, sales5);
	}
}
