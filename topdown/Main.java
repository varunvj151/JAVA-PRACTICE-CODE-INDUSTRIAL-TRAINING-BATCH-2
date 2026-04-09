/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/

public class Main
{
    static int[] dp=new int[10];
    static int sum(int n){
        if(n==0){
            return 0;
        }
        dp[n]=n+sum(n-1);
        return dp[n];
    }
	public static void main(String[] args) {
	    int n=5;
		System.out.println(sum(n));
	}
}
