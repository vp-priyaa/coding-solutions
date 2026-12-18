# Longest Palindromic Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, return *the longest* *palindromic* *substring* in `s`.

 

Original
Java
 **Example 1:** 

```
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

```

 **Example 2:** 

```
Input: s = "cbbd"
Output: "bb"

```

 

 **Constraints:** 

- `1 <= s.length <= 1000`
- `s` consist of only digits and English letters.

## Solution

**Language:** Java  
**Runtime:** 18 ms (beats 46.99%)  
**Memory:** 42.6 MB (beats 95.69%)  
**Submitted:** 2026-12-18T08:56:31.355Z  

```java
class Solution {
    public String longestPalindrome(String s) {

        int start = 0;
        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            // Odd length palindrome
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > max) {
                    max = right - left + 1;
                    start = left;
                }

                left--;
                right++;
            }

            // Even length palindrome
            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > max) {
                    max = right - left + 1;
                    start = left;
                }

                left--;
                right++;
            }
        }

        return s.substring(start, start + max);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-palindromic-substring/)