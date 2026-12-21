# DISRUN

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Catch the Bus

Chef is running to catch a bus. Chef starts at position **$0$**, and the bus starts at position **$D$**, which is **$D$ meters ahead** of Chef. Both move in the **same direction**, start at the **same moment**, and keep a **constant speed**.

Chef runs at **$X$ meters per second**, and the bus moves at **$Y$ meters per second**. Chef will give up after **$T$ seconds**.

Chef **catches the bus** if, after **$T$ seconds**, Chef's position is **equal to or ahead of** the bus's position.

Does Chef catch the bus?

### Input Format

A single line containing four space-separated integers $X$, $Y$, $T$ and $D$.

### Output Format

Print **`YES`** if Chef catches the bus, otherwise print **`NO`**.

You may print each letter in either uppercase or lowercase (for example, `yes`, `Yes` and `YES` are all accepted).

### Constraints
- $1 \le X, Y, T \le 100$
- $1 \le D \le 10000$
### Sample 1:
Input
Output
```
5 3 10 15
```
```
Yes
```
### Explanation:

After $10$ seconds Chef is at $5 \cdot 10 = 50$. The bus is at $15 + 3 \cdot 10 = 45$. Chef is ahead of the bus, so he catches it.

### Sample 2:
Input
Output
```
5 3 10 25
```
```
No
```
### Explanation:

In $10$ seconds Chef runs $50$ meters, but the bus is at $25 + 30 = 55$ meters. Chef is still behind it, so he does not catch it.

### Sample 3:
Input
Output
```
5 3 10 20
```
```
Yes
```
### Explanation:

After $10$ seconds Chef is at $50$, and the bus is at $20 + 30 = 50$. They are at the same position, so Chef catches the bus.

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T16:04:32.257Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner r = new Scanner(System.in);
		
		int x = r.nextInt();
		int y = r.nextInt();
		int t = r.nextInt();
		int d = r.nextInt();
		
		int chef = x*t;
		int bus = d+(y*t);
		
		if(chef>=bus){
		    System.out.println("Yes");
		}else{
		    System.out.println("No");
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DISRUN)