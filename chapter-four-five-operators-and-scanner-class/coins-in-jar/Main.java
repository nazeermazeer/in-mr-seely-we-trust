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
		
		coinsinjar mycoinsinjar = new coinsinjar();
		
		System.out.println("Please enter the number of quarters");
		int numquarters = myscanner.nextInt();
		
		System.out.println("Please enter the number of dimes");
		int numdimes = myscanner.nextInt();
		
		System.out.println("Please enter the number of nickels");
		int numnickels = myscanner.nextInt();
		
		System.out.println("Please enter the number of pennies");
		int numpennies = myscanner.nextInt();
		
		mycoinsinjar.setnumquarters(numquarters);
        mycoinsinjar.setnumdimes(numdimes);
        mycoinsinjar.setnumnickels(numnickels);
        mycoinsinjar.setnumpennies(numpennies);
        
        mycoinsinjar.settotdollaramount();
        
        System.out.println("Total Dollars: $" + mycoinsinjar.gettotdollaramount());
	}
}