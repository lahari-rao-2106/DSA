class Solution{
    public boolean canMakeSubsequence(String s,String t){
        int n=s.length(),a=0,b=0;
        for(int j=0;j<t.length();j++){
            int oldA=a,oldB=b;
            char c=t.charAt(j);
            if(oldA<n&&s.charAt(oldA)==c)a=oldA+1;
            if(oldB<n&&s.charAt(oldB)==c)b=oldB+1;
            b=Math.max(b,oldA<n?oldA+1:oldA);
        }
        return b>=n;
    }
}