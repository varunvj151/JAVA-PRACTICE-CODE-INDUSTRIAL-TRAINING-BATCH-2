/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Main
{
    static int search(int arr[],int key){
        int low =0;
        int high=arr.length-1;
        while(low <= high && key >= arr[low] && key<= arr[high]){
            int pos=low+((key-arr[low])*(high-low))/(arr[high]-arr[low]);
            if(arr[pos]==key){
                return pos;
            }
            if(arr[pos]<key){
                low=pos+1;
            }
            else{
                high=pos-1;
            }
        }
        return -1;
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("enter no of elements: ");
	    int n=sc.nextInt();
	    int arr[]=new int[n];
	    System.out.println("enter elements: ");
	    for(int i=0;i<n;i++){
	        arr[i]=sc.nextInt();
	    }
	    System.out.print("enter element to search: ");
	    int key=sc.nextInt();
	    int result=search(arr,key);
	    if(result == -1){
	        System.out.println("element not found ");
	    }
	    else {
	        System.out.println("elememt found at index "+result);
	    }
	}
}
