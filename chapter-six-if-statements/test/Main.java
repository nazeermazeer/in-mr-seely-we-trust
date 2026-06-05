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
	    processor myprocessor = new processor();
		
		System.out.println("Is the earth flat? Answer y for yes and n for no");
        String answer = myscanner.nextLine();
        
        myprocessor.setanswer(answer);
        
        System.out.println(myprocessor.getgrade());

	}
}
