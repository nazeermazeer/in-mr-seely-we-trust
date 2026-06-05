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
		time mytime = new time();
		
		System.out.println("hours = ");
		int hours = myscanner.nextInt();
		
		System.out.println("minutes = ");
		int minutes = myscanner.nextInt();
		
		System.out.println("seconds = ");
		int seconds = myscanner.nextInt();
		
		mytime.settime(hours,minutes,seconds);
		
		System.out.println("total seconds = " + mytime.gettime());
		
	}
}
