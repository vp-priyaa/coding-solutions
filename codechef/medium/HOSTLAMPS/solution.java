import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();

		while (T-- > 0)
		{
			int N = sc.nextInt();
			boolean[] lamps = new boolean[N + 1];

			for (int k = 1; k <= N; k++)
			{
				for (int i = k; i <= N; i += k)
					lamps[i] = !lamps[i];

				if (lamps[k] && k + 1 <= N)
					lamps[k + 1] = !lamps[k + 1];
			}

			int count = 0;
			for (int i = 1; i <= N; i++)
			{
				if (lamps[i])
					count++;
			}

			System.out.println(count);
		}
	}
}