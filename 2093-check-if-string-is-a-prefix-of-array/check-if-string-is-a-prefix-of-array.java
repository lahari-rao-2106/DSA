class Solution{
    public boolean isPrefixString(String s,String[] words){
        int i=0;
        for(String w:words){
            for(int j=0;j<w.length();j++){
                if(i==s.length()||s.charAt(i)!=w.charAt(j))return false;
                i++;
            }
            if(i==s.length())return true;
        }
        return false;
    }
}