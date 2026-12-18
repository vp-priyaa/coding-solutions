# Spiral Matrix II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a positive integer `n`, generate an `n x n` `matrix` filled with elements from `1` to `n2` in spiral order.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: [[1,2,3],[8,9,4],[7,6,5]]

```

 **Example 2:** 

```
Input: n = 1
Output: [[1]]

```

 

 **Constraints:** 

- `1 <= n <= 20`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.5 MB (beats 41.48%)  
**Submitted:** 2026-12-18T08:25:35.044Z  

```java
class Solution {
    public int[][] generateMatrix(int n) {
        int top = 0; int bottom = n-1;
        int left = 0; int right = n-1;
        int nums =1;
        int ans[][] = new int[n][n];
        while(left<=right&&top<=bottom){
            for(int j=left;j<=right;j++){
                ans[top][j]=nums++;
            }
            top++;
            for(int i=top;i<=bottom;i++){
                ans[i][right]=nums++;
            }
            right--;
            for(int j=right;j>=left;j--){
                if(left<=right){
                ans[bottom][j]=nums++;
                }
            }
            bottom--;
            for(int i=bottom;i>=top;i--){
                if(top<=bottom){
                ans[i][left]=nums++;
                }
            }
            left++;
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/spiral-matrix-ii/)