import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner r = new Scanner(System.in);
	    int v = r.nextInt();
	    
	    while(v-- >0){
	        int n = r.nextInt();
	        
	        int t = 0;
	        int t1 = 0;
	        
	        int m = 0;
	        int m1 = 0;
	        
	        for(int i=0;i<n;i++){
	            int x = r.nextInt();
	            
	            if(x>0){
	                t++;
	                if(t>t1){
	                    t1=t;
	                }
	            }else{
	                t=0;
	            }
	        }
	        for(int i=0;i<n;i++){
	            int x = r.nextInt();
	            
	            if(x>0){
	                m++;
	                if(m>m1){
	                    m1=m;
	                }
	                }else{
	                    m=0;
	                }
	            }
	            if(t1>m1){
	                System.out.println("TARA");
	            }
	            else if(m1>t1){
	                System.out.println("NEEL");
	            }else{
	                System.out.println("DRAW");
	            }
	        }

	}
}
