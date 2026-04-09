/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Main
{
    static final int max=10;
    static int[][] adjmatrix =new int[max][max];
    static int[] visited=new int[max];
    static int n;
    static void bfs(int start){
        int[] queue=new int[max];
        int front=0,rear=0;
        System.out.print(start+" ");
        visited[start]=1;
        queue[rear++]=start;
        while(front<rear){
            int current=queue[front++];
            for(int i=0;i<n;i++){
                if(adjmatrix[current][i]==1 && visited[i]==0){
                    System.out.print(i+" ");
                    visited[i]=1;
                    queue[rear++]=i;
                }
            }
        }
    }
    
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int edges,u,v;
	    System.out.print("Enter no of vertices: ");
	    n=sc.nextInt();
	    System.out.print("Enter no of edges: ");
	    edges=sc.nextInt();
	    for(int i=0;i<n;i++){
	        visited[i]=0;
	        for(int j=0;j<n;j++){
	            adjmatrix[i][j]=0;
	        }
	    }
	    for(int i=0;i<edges;i++){
	        System.out.print("Enter edges(u,v): ");
	        u=sc.nextInt();
	        v=sc.nextInt();
	        adjmatrix[u][v]=1;
	        adjmatrix[v][u]=1;
	    }
	    System.out.print("BFS traversal starting from vertex 0: ");
	    bfs(0);
	    
	}
}
