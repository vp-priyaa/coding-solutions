# BADGEMAX

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Anonymous Badges

There are $N$ people at a party, and person $i$ wears a badge with the integer $A_i$ written on it. A person is *anonymous* if at least one other person has the same integer written on their badge.

You may change the integer on **at most one** person's badge to any positive integer.

What is the maximum possible number of anonymous people?

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input.
- The first line of each test case contains a single integer $N$ — the number of people.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ — the integers written on the badges.
### Output Format

For each test case, output on a new line the maximum possible number of anonymous people.

### Constraints
- $1 \leq T \leq 100$
- $2 \leq N \leq 100$
- $1 \leq A_i \leq N$
### Sample 1:
Input
Output
```
3
5
1 1 1 2 3
4
1 2 3 4
6
4 4 5 5 5 6

```
```
5
2
6

```
### Explanation:

 **Test case 1:** Change the $2$ to a $3$. All five people are now anonymous.

 **Test case 2:** Change the $4$ to a $1$. The two people with $1$ on their badges are now anonymous, and it can be shown that no single change does better.

 **Test case 3:** Change the $6$ to a $4$. All six people are now anonymous.

## Solution

**Language:** Java  
**Runtime:** 0.32 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T15:23:04.714Z  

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
		    int [] count = new int[n+2];
		    
		    for(int i = 0;i<n;i++){
		        int value = r.nextInt();
		        count[value]++;
		    }
		    int max = 0;
		    
		    for(int i=1;i<=n;i++){
		        if(count[i]>=2){
		            max+=count[i];
		        }
		    }
		    for(int i=1;i<=n;i++){
		        if(count[i]==0){
		            continue;
		        }
		        for(int j=1;j<=n;j++){
		            if(i==j){
		                continue;
		            }
		            count[i]--;
		            count[j]++;
		            
		            int total = 0;
		            
		            for(int k=1;k<=n;k++){
		                if(count[k]>=2){
		                    total+=count[k];
		                }
		            }
		            if(total>max){
		                max=total;
		            }
		            count[i]++;
		            count[j]--;
		        }
		    }
		    System.out.println(max);
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/BADGEMAX)