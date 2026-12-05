class Solution {
    public String decryptMessage(String s) {
        StringBuilder sb = new StringBuilder();
        for(String tak:s.split(" ")){
            int h = tak.indexOf('#');
            int shift = (int)(Long.parseLong(tak.substring(h+1))%26);
            if(sb.length()>0)sb.append(' ');
            for(int i=0;i<h;i++){
                sb.append((char)('a'+(tak.charAt(i)-'a'-shift+26)%26));
            }
        }
        return sb.toString();
    }
}