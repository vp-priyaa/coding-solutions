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
			int m = (int) readLong(in);
			int[] suf = new int[n + 2];          /
			for (int i = 0; i < n; i++) suf[(int) readLong(in)]++;
			for (int x = n - 1; x >= 1; x--) suf[x] += suf[x + 1];

			int[] cntB = new int[n + 1];
			for (int j = 0; j < m; j++) cntB[(int) readLong(in)]++;
			int[] b = new int[m];
			int idx = 0;
			for (int v = n; v >= 1; v--)
				for (int c = 0; c < cntB[v]; c++) b[idx++] = v;
			long[] p = new long[m + 1];
			for (int i = 0; i < m; i++) p[i + 1] = p[i] + b[i];

			int best = Integer.MAX_VALUE;

			
			for (int k = 0; k <= m; k++) {
				if (p[k] >= n) { best = Math.min(best, k); break; }
			}

			for (int pos = 0; pos < m; pos++) {
				if (pos > 0 && b[pos] == b[pos - 1]) continue; the same result
				long r = suf[b[pos] + 1];
				int lo = 0, hi = m - 1;
				long fh = (hi <= pos) ? p[hi] : p[hi + 1] - b[pos];
				if (fh < r) continue;
				while (lo < hi) {
					int mid = (lo + hi) >>> 1;
					long f = (mid <= pos) ? p[mid] : p[mid + 1] - b[pos];
					if (f >= r) hi = mid; else lo = mid + 1;
				}
				best = Math.min(best, 1 + lo);
			}
			sb.append(best == Integer.MAX_VALUE ? -1 : best).append('\n');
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