class Solution{
    public boolean isPrefixString(String s,String[] words){
        int pos=0;
        for(String w:words){
            if(pos+w.length()>s.length())return false;
            if(!s.regionMatches(pos,w,0,w.length()))return false;
            pos+=w.length();
            if(pos==s.length())return true;
        }
        return false;
    }
}