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
		
		triangle mytriangle = new triangle();
		
		System.out.println("Use the keys on your keyboard to enter in");
		System.out.println("SIDE A");
		System.out.println("of your triangle, and then press the Enter key.");
		int sidea = myscanner.nextInt();
		
		System.out.println("Use the keys on your keyboard to enter in");
		System.out.println("SIDE B");
		System.out.println("of your triangle, and then press the Enter key.");
		int sideb = myscanner.nextInt();
		
		System.out.println("Use the keys on your keyboard to enter in");
		System.out.println("SIDE C");
		System.out.println("of your triangle, and then press the Enter key.");
		int sidec = myscanner.nextInt();
		
		mytriangle.setarea(sidea, sideb, sidec);
		
		System.out.println("The area of the triangle will now show up on your screen momentarily");
		System.out.println(mytriangle.getarea());
	}
}
