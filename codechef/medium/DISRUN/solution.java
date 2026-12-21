import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner r = new Scanner(System.in);
		
		int x = r.nextInt();
		int y = r.nextInt();
		int t = r.nextInt();
		int d = r.nextInt();
		
		int chef = x*t;
		int bus = d+(y*t);
		
		if(chef>=bus){
		    System.out.println("Yes");
		}else{
		    System.out.println("No");
		}

	}
}
