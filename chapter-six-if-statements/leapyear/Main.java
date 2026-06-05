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
        
        leapyear myleapyear = new leapyear();
        
        System.out.println("Please enter a year greater than 1582:");
        int year = myscanner.nextInt();
        
        if (year < 1582){
            System.out.println("Come back when you have found a number that is not smaller than 1582!");
        }
        else{
            myleapyear.setleapyear(year);
            System.out.println(myleapyear.getleapyear());
        }
	}
}
