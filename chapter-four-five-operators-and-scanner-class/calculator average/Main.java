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
		
		calcaverage mycalcaverage = new calcaverage();
		
		System.out.println("what yo number number one");
		int num1 = myscanner.nextInt();
		
		System.out.println("what yo number number two");
		int num2 = myscanner.nextInt();
		
		System.out.println("what yo number three");
		int num3 = myscanner.nextInt();
		
		mycalcaverage.setaverage(num1, num2, num3);
		
		System.out.println("yo average is:" + mycalcaverage.getaverage());
		
		
	}
}
