# Sum of Number and Its Reverse

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a  **non-negative**  integer `num`, return `true` *if* `num` *can be expressed as the sum of any  **non-negative**  integer and its reverse, or* `false` *otherwise.* 

 

Original
Java
 **Example 1:** 

 **Input:**  num = 443

 **Output:**  true

 **Explanation:** 

172 + 271 = 443, where 271 is the reverse of 172. Therefore, we return true.

 **Example 2:** 

 **Input:**  num = 63

 **Output:**  false

 **Explanation:** 

63 cannot be expressed as the sum of a non-negative integer and its reverse. Therefore, we return false.

 **Example 3:** 

 **Input:**  num = 181

 **Output:**  true

 **Explanation:** 

140 + 041 = 181, where 041 represents 41, the reverse of 140. Reversed numbers may contain leading zeros. Therefore, we return true.

 

 **Constraints:** 

- 0 <= num <= 105

## Solution

**Language:** Java  
**Runtime:** 156 ms (beats 19.09%)  
**Memory:** 41.8 MB (beats 72.04%)  
**Submitted:** 2026-12-11T09:33:10.455Z  

```java

class Solution {
    public boolean sumOfNumberAndReverse(int num) {

        for (int i = 0; i <= num; i++) {

            int reverse = 0;
            int temp = i;

            while (temp > 0) {
                int digit = temp % 10;
                reverse = reverse * 10 + digit;
                temp = temp / 10;
            }

            if (i + reverse == num) {
                return true;
            }
        }

        return false;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/sum-of-number-and-its-reverse/)