/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

public class Main
{
    static int n=2;
    static int[][] cost={
        {3,1},
        {2,4}
    };
    static boolean[] assigned =new boolean[n];
    static int mincost=Integer.MAX_VALUE;
	public static void main(String[] args) {
	    findmincost(0,0);
		System.out.println("Minimum assignment cost = "+ mincost);
	}
	static void findmincost(int worker,int currentcost){
	    if(worker==n){
	        mincost=Math.min(mincost,currentcost);
	        return;
	    }
	    for(int job=0;job<n;job++){
	        if(!assigned[job]){
	            findmincost(worker+1,currentcost+cost[worker][job]);
	            assigned[job]=false;
	        }
	    }
	}
}