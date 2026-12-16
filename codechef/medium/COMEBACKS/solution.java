import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner r = new Scanner(System.in);
		int t = r.nextInt();
		while(t-->0){
		    int n = r.nextInt();
		    boolean[]seen = new boolean[101];
		    int prev = -1;
		    int count = 0;
		    for(int i=0;i<n;i++){
		        int a = r.nextInt();
		        if(a!=prev && seen[a]){
		            count++;
		        }
		        seen[a]=true;
		        prev = a;
		    }
		    System.out.println(count);
		}

	}
}
