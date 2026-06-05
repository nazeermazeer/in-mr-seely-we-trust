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
		
		sphere mysphere = new sphere();
		
		System.out.println("Please provide the radius of your sphere now.");
		int radius = myscanner.nextInt();
		
		mysphere.setdimensions(radius);
		
		System.out.println("The volume of the sphere is: " + mysphere.getvolume() + ". The surface area of the sphere is: " + mysphere.getsurfacearea());
	}
}
