/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
	    int[][] graph ={
	        {0,1,1},
	        {1,0,1},
	        {1,1,0}
	    };
	    if(isHamiltonian(graph)){
	        System.out.println("Hamiltonian circuit exists");
	    }
	    else{
	        System.out.println("Hamiltonian circuit does not exists");
	    }
	}
	static boolean isHamiltonian(int[][] graph){
	    if(graph[0][1]==1 && graph[1][2]==1 && graph[2][0]==1){
	        return true;
	    }
	    return false;
	}
}