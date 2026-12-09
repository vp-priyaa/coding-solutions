import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));
		int t = (int) readLong(in);
		StringBuilder sb = new StringBuilder();
		while (t-- > 0) {
			int n = (int) readLong(in);
			long[] key = new long[n];
			for (int i = 0; i < n; i++) {
				long a = readLong(in);
				key[i] = a * 262144L + i;   // 262144 = 2^18 > 2*10^5, so index fits in the low bits
			}
			Arrays.sort(key);
			for (int i = 0; i < n; i++) {
				sb.append((key[i] % 262144L) + 1);
				sb.append(i + 1 < n ? ' ' : '\n');
			}
		}
		System.out.print(sb);
	}

	static long readLong(DataInputStream in) throws IOException {
		int b = in.read();
		while (b < '0' || b > '9') b = in.read();
		long r = 0;
		while (b >= '0' && b <= '9') {
			r = r * 10 + (b - '0');
			b = in.read();
		}
		return r;
	}
}