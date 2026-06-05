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
		
		calculator mycalculator = new calculator();
		
		System.out.println("In the following line, please use the number keys or number pad to indicate your first number. When you are done, you may hit the enter key. If you make a mistake, then you can hit the backspace button to get rid of the last number. You may use the arrow keys to navigate your first number.");
		double num1 = myscanner.nextDouble();
		
		System.out.println("In the following line, please use the number keys or number pad to indicate your second number. When you are done, you may hit the enter key. If you make a mistake, then you can hit the backspace button to get rid of the last number. You may use the arrow keys to navigate your second number.");
		double num2 = myscanner.nextDouble();
		
		mycalculator.setnumbers(num1, num2);
		
		System.out.println("The sum, difference, and product will now be shown on the screen. Maybe you can learn from these math facts to the point where you will be able to calculate not only the sum, but also the difference and product in your head... So you can stop requiring a calculator to do basic functions...");
		System.out.println("The sum is: " + mycalculator.getsum());
		System.out.println("The difference is: " + mycalculator.getdiff());
		System.out.println("The product is: " + mycalculator.getproduct());
	}
}
