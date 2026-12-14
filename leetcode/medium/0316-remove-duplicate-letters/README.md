# Remove Duplicate Letters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, remove duplicate letters so that every letter appears once and only once. The relative order of the letters that were not removed must be preserved. You must make sure your result is  **the smallest in lexicographical order**  among all possible results.

 

Original
Java
 **Example 1:** 

```
Input: s = "bcabc"
Output: "abc"

```

 **Example 2:** 

```
Input: s = "cbacdcbc"
Output: "acdb"

```

 

 **Constraints:** 

- 1 <= s.length <= 104
- s consists of lowercase English letters.

 

 **Note:**  This question is the same as 1081: https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 40.57%)  
**Memory:** 43.3 MB (beats 46.43%)  
**Submitted:** 2026-12-14T08:47:12.221Z  

```java
class Solution {
    public String removeDuplicateLetters(String s) {
        int len = s.length();
        boolean pres[] = new boolean[26];
        int last[] = new int[26];

        for(int i =0;i<26;i++) last[i] = -1;
        for(int i =0;i<len;i++) last[s.charAt(i) - 97] = i;

        Stack<Character> stack = new Stack<>();

        for(int i =0;i<len;i++) {
            char ch = s.charAt(i);
            if(pres[ch - 97] == true) continue;
            while(!stack.isEmpty() && stack.peek() > ch && last[stack.peek() - 97] > i) {
                pres[stack.peek() - 97] = false;
                stack.pop();
            }
            stack.push(ch);
            pres[ch-97] = true;
        }

        StringBuilder result = new StringBuilder("");
        while(!stack.isEmpty())result.append(stack.pop());
        return (result.reverse()).toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/remove-duplicate-letters/)