class Solution{
    public int firstMatchingIndex(String s){
        return solve(s,0);
    }
    int solve(String s,int i){
        if(i>s.length()-1-i)return -1;
        if(s.charAt(i)==s.charAt(s.length()-1-i))return i;
        return solve(s,i+1);
    }
}