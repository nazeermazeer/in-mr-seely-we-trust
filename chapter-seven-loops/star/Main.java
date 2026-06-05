/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		for(int row=1; row <= 10; row++){
		    for (int space = 10; space > 0; space--){
		        System.out.print(" ");
		    }
		    for (int col =1; col <= row; row++){
		        System.out.print("*");
		    }
		    System.out.println();
		}
	}
}
