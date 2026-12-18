# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

``` ```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

``` ```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T09:14:54.655Z  

```java
class Solution {
    public int longestUniqueSubstr(String s) {
        ArrayList<Character> m = new ArrayList<>();
        int max = 0;
        int start = 0;
        for(int i=0;i<s.length();i++){
            while(m.contains(s.charAt(i))){
                m.remove(start);
            }
            while(!m.contains(s.charAt(i))){
                m.add(s.charAt(i));
            }
            if(max<m.size()){
                max=m.size();
            }
        }
        return max;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)