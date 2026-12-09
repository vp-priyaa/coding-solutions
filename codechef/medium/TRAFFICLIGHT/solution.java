import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int g = sc.nextInt();
		int r = sc.nextInt();
		int t = sc.nextInt();
		int pos = t % (g + r);
		if (pos < g) {
			System.out.println("GREEN");
		} else {
			System.out.println("RED");
		}
	}
}