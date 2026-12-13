class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            int n=s.charAt(i)-'0';
            sb.setCharAt(i,(char)(s.charAt(i-1)+n));
        }
        return sb.toString();
    }
}