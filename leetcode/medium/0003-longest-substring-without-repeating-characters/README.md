# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the **longest** **substring** without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- `0 <= s.length <= 105`
- `s` consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 292 ms (beats 6.38%)  
**Memory:** 47 MB (beats 94.60%)  
**Submitted:** 2026-12-18T08:44:15.249Z  

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        ArrayList<Character>m = new ArrayList<>();
        int max = 0;
        int start = 0;
        for(int i=0;i<s.length();i++){
            while(m.contains(s.charAt(i))){
                m.remove(start);
            }
            if(!m.contains(s.charAt(i))){
                m.add(s.charAt(i));

                if(max<m.size()){
                    max=m.size();
                }
            }
        }
        return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)