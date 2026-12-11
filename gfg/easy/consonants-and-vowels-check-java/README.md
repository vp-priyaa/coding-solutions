# Check Consonants and Vowels

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string  **s,**  containing only lowercase letters. Count the number of vowels and the number of consonants.

- If vowel count > consonant return 1.
- If vowel count < consonant return -1.
- If vowel count = consonant return 0.

 **Examples:** 

```
Input: s = thequickbrownfoxjumpsoverthelazydog
Output: -1
Explanation: The string contains 11 vowels and 24 consonants. Since the number of consonants is greater than the number of vowels, the output is -1
```

```
Input: s = aaaaaa
Output: 1
Explanation: The string contains 6 vowels and 0 consonants. Since the number of consonants is lesser than the number of vowels, the output is 1
```

```
Input: s = abab
Output: 0
Explanation: The string contains 2 vowels and 2 consonants. Since the number of consonants is same as than the number of vowels, the output is 0
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T09:42:53.054Z  

```java

class Solution {
    static int checkString(String s) {

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {

                vowels++;

            } else {

                consonants++;
            }
        }

        if (vowels > consonants) {
            return 1;
        }
        else if (vowels < consonants) {
            return -1;
        }
        else {
            return 0;
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/consonants-and-vowels-check-java/1)