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