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
		
		softwaresales mysoftwaresales = new softwaresales();
		
		System.out.println("Please put in the number of software sales:");
		int unitssold = myscanner.nextInt();
		
		mysoftwaresales.setunitssold(unitssold);
		
		mysoftwaresales.setdiscount();
		
		mysoftwaresales.settotalcost();
		
		System.out.println("The following are displayed in this order: Units sold, discount, total cost.");
		System.out.print(unitssold);
        System.out.print("    ");
		System.out.print(mysoftwaresales.getdiscount());
		System.out.print("    ");
		System.out.println(mysoftwaresales.gettotalcost());
	}
}
