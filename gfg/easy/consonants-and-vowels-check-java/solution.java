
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
