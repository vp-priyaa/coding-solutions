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
		    int [] count = new int[n+2];
		    
		    for(int i = 0;i<n;i++){
		        int value = r.nextInt();
		        count[value]++;
		    }
		    int max = 0;
		    
		    for(int i=1;i<=n;i++){
		        if(count[i]>=2){
		            max+=count[i];
		        }
		    }
		    for(int i=1;i<=n;i++){
		        if(count[i]==0){
		            continue;
		        }
		        for(int j=1;j<=n;j++){
		            if(i==j){
		                continue;
		            }
		            count[i]--;
		            count[j]++;
		            
		            int total = 0;
		            
		            for(int k=1;k<=n;k++){
		                if(count[k]>=2){
		                    total+=count[k];
		                }
		            }
		            if(total>max){
		                max=total;
		            }
		            count[i]++;
		            count[j]--;
		        }
		    }
		    System.out.println(max);
		}

	}
}
