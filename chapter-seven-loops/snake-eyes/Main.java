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
		snakeeyescounter mysnakeeyescounter = new snakeeyescounter();
		
		char playagain = 'n';
		
		do{
		    mysnakeeyescounter.play();
		    
		    System.out.println("Number of rolls before snake eyes:" + mysnakeeyescounter.getrollcount());
		    
		    System.out.println("Do you want to play again? y-yes or n-no");
		    playagain = myscanner.next().charAt(0);
		}while(playagain =='y');
		
		System.out.println("Game Over: Thanks for playing");
	}
}
