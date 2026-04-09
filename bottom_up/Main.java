/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
	    int n=5;
	    int[] dp=new int[n+1];
	    dp[0]=0;
	    for(int i=1;i<=n;i++){
	        dp[i]=dp[i-1]+i;
	    }
		System.out.println(dp[n]);
	}
}
