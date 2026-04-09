/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    static int v=3;
    static int maxflow(int[][] graph,int s,int t){
        int flow =0;
        flow=Math.min(graph[0][1],graph[1][2]);
        return flow;
    }
	public static void main(String[] args) {
	    int [][] graph={
	        {0,10,0},
	        {0,0,6},
	        {0,0,0}
	    };
		System.out.println("Maximum Flow = "+maxflow(graph,0,2));
	}
}
