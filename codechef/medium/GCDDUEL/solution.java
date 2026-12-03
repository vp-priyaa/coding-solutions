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
			int K = sc.nextInt();
			int[] A = new int[N];

			for (int i = 0; i < N; i++)
				A[i] = sc.nextInt();

			boolean[] canChange = new boolean[N];
			int changeableCount = 0;


			for (int i = 0; i < N; i++)
			{
				if (A[i] == 1)
					continue;

				canChange[i] = true;

				for (int j = 0; j < N; j++)
				{
					if (i != j && gcd(A[i], A[j]) > 1)
					{
						canChange[i] = false;
						break;
					}
				}

				if (canChange[i])
					changeableCount++;
			}

			boolean hasLegalMove = false;

			for (int i = 0; i < N; i++)
			{
				if (!canChange[i])
					continue;

				long lcm = 1;

				for (int j = 0; j < N; j++)
				{
					if (i == j)
						continue;

					lcm = lcm / gcd((int) lcm, A[j]) * A[j];

					if (lcm > K)
						break;
				}

				if (lcm <= K && gcd(A[i], (int) lcm) == 1)
				{
					hasLegalMove = true;
					break;
				}
			}

			if (hasLegalMove && changeableCount % 2 == 1)
				System.out.println("Alice");
			else
				System.out.println("Bob");
		}
	}

	static int gcd(int a, int b)
	{
		while (b != 0)
		{
			int remainder = a % b;
			a = b;
			b = remainder;
		}
		return a;
	}
}