class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                ans.append((char)(s.charAt(i-1)+(s.charAt(i)-'0')));
            }else{
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }
}