import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0)
        {
            int n = sc.nextInt();
            long s = sc.nextLong();

            long[] d = new long[n];

            for (int i = 0; i < n; i++)
            {
                d[i] = sc.nextLong();
            }

            long maxNeed = 0;
            boolean possible = true;

            for (int i = 0; i < n; i++)
            {
                long a = sc.nextLong();

                long diff = a - d[i];

                if (diff > 0)
                {
                    long need = (diff + 1) / 2;

                    if (need > d[i])
                    {
                        possible = false;
                    }

                    if (need > maxNeed)
                    {
                        maxNeed = need;
                    }
                }
            }

            if (possible)
            {
                System.out.println(s + 4 * maxNeed);
            }
            else
            {
                System.out.println(-1);
            }
        }

        sc.close();
    }
}