import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int A = sc.nextInt();
		int B = sc.nextInt();
		int C = sc.nextInt();

		if (A >= 35 && B >= 35 && C >= 35 && A + B + C >= 120)
			System.out.println("PASS");
		else
			System.out.println("FAIL");
	}
}