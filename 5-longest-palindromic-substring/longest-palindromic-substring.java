class Solution{
    int start=0,max=0;
    void expand(String s,int l,int r){
        if(l<0||r>=s.length()||s.charAt(l)!=s.charAt(r))return;
        if(r-l+1>max){
            max=r-l+1;
            start=l;
        }
        expand(s,l-1,r+1);
    }
    public String longestPalindrome(String s){
        for(int i=0;i<s.length();i++){
            expand(s,i,i);
            expand(s,i,i+1);
        }
        return s.substring(start,start+max);
    }
}