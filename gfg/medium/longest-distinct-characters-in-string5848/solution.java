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