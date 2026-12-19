# Minimum Size Subarray Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of positive integers `nums` and a positive integer `target`, return *the **minimal length** of a **subarray** whose sum is greater than or equal to* `target`. If there is no such subarray, return `0` instead.

 

Original
Java
 **Example 1:** 

```
Input:
int target = 7;
int[] nums = new int[]{2, 3, 1, 2, 4, 3};
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.

```

 **Example 2:** 

```
Input:
int target = 4;
int[] nums = new int[]{1, 4, 4};
Output: 1

```

 **Example 3:** 

```
Input:
int target = 11;
int[] nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1};
Output: 0

```

 

 **Constraints:** 

- `1 <= target <= 109`
- `1 <= nums.length <= 105`
- `1 <= nums[i] <= 104`

 

 **Follow up:** If you have figured out the `O(n)` solution, try coding another solution of which the time complexity is `O(n log(n))`.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 30.20%)  
**Memory:** 68.4 MB (beats 91.84%)  
**Submitted:** 2026-12-19T04:14:41.979Z  

```java
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int sum=0;
        int min=Integer.MAX_VALUE;
        for (int j=0;j<nums.length;j++) {
            sum+=nums[j];
            while (sum>=target) {
                int len=j-i+1;
                if(len<min) {
                    min=len;
                }
                sum-=nums[i];
                i++;
            }
        }
        if (min==Integer.MAX_VALUE) {
            return 0;
        }
        return min;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-size-subarray-sum/)