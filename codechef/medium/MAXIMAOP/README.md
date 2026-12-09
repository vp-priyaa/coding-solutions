# MAXIMAOP

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Maxima Operation

For an array $A$ and an integer $K$, consider the following process:

- While $A$ is not empty and $K \lt \max(A)$: set $K := \max(A) - K$, and then delete one occurrence of $\max(A)$ from $A$.

You are given an array $A$ of $N$ positive integers and $Q$ queries. In the $i$-th query you are given an integer $K_i$: run the process on a fresh copy of $A$ starting with $K = K_i$, and find how many elements get deleted.

The queries are independent: every query starts from the original array $A$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of three lines of input. The first line of each test case contains two space-separated integers $N$ and $Q$ — the length of the array and the number of queries. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$. The third line contains $Q$ space-separated integers $K_1, K_2, \ldots, K_Q$.
### Output Format

For each test case, output on a new line $Q$ space-separated integers: the $i$-th of them should be the number of elements deleted when the process starts with $K = K_i$.

### Constraints
- $1 \leq T \leq 10^4$
- $2 \leq N \leq 2 \cdot 10^5$
- $1 \leq Q \leq 2 \cdot 10^5$
- $1 \leq A_i \leq 10^9$
- $1 \leq K_i \leq 10^9$
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
- The sum of $Q$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
2
4 5
2 6 3 5
1 2 3 4 7
3 4
4 4 4
1 2 3 4
```

```
1 3 4 2 0
3 3 3 0
```

### Explanation:

 **Test case $1$:** 

- $K = 1$: $1 \lt 6$, so $K$ becomes $6 - 1 = 5$ and $6$ is deleted, leaving $[2, 3, 5]$. Now $K = 5$ is not less than $5$, so the process stops after $1$ deletion.
- $K = 3$: $K$ goes $3 \to 6 - 3 = 3 \to 5 - 3 = 2 \to 3 - 2 = 1 \to 2 - 1 = 1$ while $6, 5, 3, 2$ are deleted. The array becomes empty, so all $4$ elements are deleted.
- $K = 7$: $K$ is not less than $\max(A) = 6$, so nothing is deleted.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T16:04:08.315Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/MAXIMAOP)