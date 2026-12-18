# Longest Palindromic Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, return the longest palindromic substring in s. If there are multiple answers, return the one that appears **first** in the given string **s**.

 **Examples :** 

```
Input: s = "forgeeksskeegfor"
Output: geeksskeeg
Explanation: There are several possible palindromic substrings like "kssk", "ss", "eeksskee" etc. But the substring "geeksskeeg" is the longest among all.

``` ```
Input: s = "abacac"
Output: aba
Explanation: The palindromic substrings "aba", "aca" and "cac" all have the same length. Since "aba" appears first, it is the answer.
``` ```
Input: s = "geeks"
Output: ee
Explanation: The longest palindromic substring present in the given string is "ee".
```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T09:46:06.088Z  

```java
class Solution {
    public String getLongestPal(String s) {

        int max = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {

            // Odd length palindrome
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {

                int len = right - left + 1;

                if (len > max) {
                    max = len;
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

                int len = right - left + 1;

                if (len > max) {
                    max = len;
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-palindrome-in-a-string1956/1)