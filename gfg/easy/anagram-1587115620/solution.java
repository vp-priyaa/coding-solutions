import java.util.*;

class Solution {
    public static boolean areAnagrams(String s1, String s2) {

       

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }
}