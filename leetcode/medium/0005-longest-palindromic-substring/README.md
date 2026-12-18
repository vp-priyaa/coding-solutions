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
**Runtime:** 0 ms  
**Memory:** 42.2 MB  
**Submitted:** 2026-12-18T08:55:25.790Z  

```java
class Solution {
    public String longestPalindrome(String s) {
        int max=0;
        String smax = "";

        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String a = s.substring(i,j);
                StringBuilder b = new  StringBuilder(a);
                b.reverse();

                if(a.equals(String.valueOf(b))){
                    if(a.length()>max){
                        max=a.length();
                        smax = a;
                    }
                }
            }
        }
        return smax;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-palindromic-substring/)