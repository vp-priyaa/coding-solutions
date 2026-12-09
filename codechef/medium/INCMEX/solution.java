import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));
		final long MOD = 998244353L;
		int t = (int) readLong(in);
		StringBuilder sb = new StringBuilder();
		while (t-- > 0) {
			int n = (int) readLong(in);
			int[] a = new int[n];
			for (int i = 0; i < n; i++) a[i] = (int) readLong(in);
			int[] cnt = new int[n];
			int[] stack = new int[n];
			int top = 0;
			long ans = 1;
			for (int i = n - 1; i >= 0; i--) {
				while (top > 0 && a[stack[top - 1]] <= a[i]) top--;
				cnt[i] = 1 + (top == 0 ? 0 : cnt[stack[top - 1]]);
				stack[top++] = i;
				ans = ans * cnt[i] % MOD;
			}
			sb.append(ans).append('\n');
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