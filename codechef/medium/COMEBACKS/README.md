# COMEBACKS

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Artist Comebacks

Chef listened to $N$ songs on a music streaming service. The $i$-th song was by artist $A_i$.

An artist makes a **comeback** whenever Chef listens to them right after listening to a different artist, provided Chef has listened to that artist at least once before.

Formally, index $i$ ($2 \leq i \leq N$) is a comeback if $A_i \neq A_{i-1}$ and $A_i = A_j$ for some $j \lt i$.

Count the total number of comebacks.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input.
- The first line of each test case contains a single integer $N$ — the number of songs.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ — the artist IDs.
### Output Format

For each test case, output on a new line the total number of comebacks.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 100$
- $1 \leq A_i \leq 100$
### Sample 1:
Input
Output
```
4
7
1 2 1 1 3 2 1
4
5 5 5 5
5
3 1 4 1 5
6
2 7 2 7 7 2

```
```
3
0
1
3

```
### Explanation:

 **Test case 1:** The comebacks are at indices $3$, $6$ and $7$.

 **Test case 2:** Chef only listened to artist $5$, so there are no comebacks.

 **Test case 3:** The only comeback is at index $4$.

 **Test case 4:** The comebacks are at indices $3$, $4$ and $6$.

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T15:10:52.270Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner r = new Scanner(System.in);
		int t = r.nextInt();
		while(t-->0){
		    int n = r.nextInt();
		    boolean[]seen = new boolean[101];
		    int prev = -1;
		    int count = 0;
		    for(int i=0;i<n;i++){
		        int a = r.nextInt();
		        if(a!=prev && seen[a]){
		            count++;
		        }
		        seen[a]=true;
		        prev = a;
		    }
		    System.out.println(count);
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/COMEBACKS)