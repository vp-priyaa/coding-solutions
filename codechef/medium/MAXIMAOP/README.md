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
**Submitted:** 2026-12-09T16:06:19.939Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] suffix = new int[n + 2];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                suffix[x]++;
            }

            for (int i = n - 1; i >= 1; i--) {
                suffix[i] = suffix[i] + suffix[i + 1];
            }

            int[] frequency = new int[n + 1];

            for (int i = 0; i < m; i++) {
                int x = sc.nextInt();
                frequency[x]++;
            }

            int[] power = new int[m];

            int index = 0;

            for (int i = n; i >= 1; i--) {

                for (int j = 0; j < frequency[i]; j++) {

                    power[index] = i;
                    index++;
                }
            }

            long[] prefix = new long[m + 1];

            for (int i = 0; i < m; i++) {

                prefix[i + 1] = prefix[i] + power[i];
            }

            int answer = Integer.MAX_VALUE;

            for (int k = 0; k <= m; k++) {

                if (prefix[k] >= n) {

                    answer = k;
                    break;
                }
            }

            for (int pos = 0; pos < m; pos++) {

                if (pos > 0 && power[pos] == power[pos - 1]) {
                    continue;
                }

                long required = suffix[power[pos] + 1];

                int low = 0;
                int high = m - 1;

                long maximum;

                if (high <= pos) {
                    maximum = prefix[high];
                } else {
                    maximum = prefix[high + 1] - power[pos];
                }

                if (maximum < required) {
                    continue;
                }

                while (low < high) {

                    int mid = (low + high) / 2;

                    long sum;

                    if (mid <= pos) {
                        sum = prefix[mid];
                    } else {
                        sum = prefix[mid + 1] - power[pos];
                    }

                    if (sum >= required) {
                        high = mid;
                    } else {
                        low = mid + 1;
                    }
                }

                int total = 1 + low;

                answer = Math.min(answer, total);
            }

            if (answer == Integer.MAX_VALUE) {
                System.out.println(-1);
            } else {
                System.out.println(answer);
            }

            t--;
        }

        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MAXIMAOP)