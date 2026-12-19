class Solution{
    public boolean isPrefixString(String s,String[] words){
        String ans="";
        for(String w:words){
            ans+=w;
            if(ans.length()>s.length())return false;
            if(s.startsWith(ans)&&ans.length()==s.length())return true;
            if(!s.startsWith(ans))return false;
        }
        return false;
    }
}